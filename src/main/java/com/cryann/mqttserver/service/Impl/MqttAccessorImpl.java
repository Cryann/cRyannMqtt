package com.cryann.mqttserver.service.Impl;

import com.cryann.mqttserver.modle.Accessor;
import com.cryann.mqttserver.modle.AccessorStore;
import com.cryann.mqttserver.modle.MqttSendMessage;
import com.cryann.mqttserver.modle.Topic;
import com.cryann.mqttserver.repository.AccessorRepository;
import com.cryann.mqttserver.repository.TopicRepository;
import com.cryann.mqttserver.service.MqttAccessor;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.handler.codec.mqtt.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.regex.Pattern;

/**
 * @author cRyann
 * @date 2018/12/20 0020 10:24
 * @description:
 */
@Slf4j
@Service("mqttAccessor")
public class MqttAccessorImpl implements MqttAccessor {

    @Autowired
    AccessorStore accessorStore;
    @Autowired
    AccessorRepository accessorRepository;
    @Autowired
    TopicRepository topicRepository;

    @Override
    public boolean sendMsg(MqttSendMessage msg) {
        Channel channel = msg.getChannel();
        MqttPublishMessage message = (MqttPublishMessage) MqttMessageFactory.newMessage(
                new MqttFixedHeader(msg.getMessageType(), msg.isDup(), msg.getQos(), msg.isRetain(), msg.getRemainingLength()),
                new MqttPublishVariableHeader(msg.getTopic(), msg.getMessageId()),
                Unpooled.buffer().writeBytes(msg.getByteBuf())
        );
        channel.writeAndFlush(message.retain());
        return true;
    }

    @Override
    public boolean addAccessor(Channel channel, MqttConnectMessage message) {
        String id = channel.id().asShortText();
        Accessor accessor = accessorRepository.findByChannelId(id);
        if ( accessor == null ) {
            accessor = new Accessor();
            accessor.setChannelId(id);
            accessor.setAccessorName(message.payload().userName());
            accessor.setAccessorIp(channel.remoteAddress().toString());
            accessor.setActiveTime(System.currentTimeMillis());
            accessor.setChannel(channel);
            accessorRepository.save(accessor);
            accessorStore.addContext(accessor);
            return true;
        }
        return false;
    }

    @Override
    public boolean delAccessor(Channel channel) {
        String id = channel.id().asShortText();
        Accessor accessor = accessorRepository.findByChannelId(id);
        if ( accessor != null ) {
            accessorRepository.delete(accessor);
            accessorStore.delContext(accessor);
            return true;
        }
        return false;
    }

    @Override
    public Accessor getAccessor(Accessor accessor) {
        return null;
    }

    @Override
    public Set<Channel> getAccessor(String topicFilter) {
        Set<Channel> channels = new HashSet<>();
        // TODO 根据Access 获取Channel
        getTopicNames(topicFilter).forEach(a -> {
            a.setChannel(accessorStore.getContext(a.getChannelId()).getChannel());
            channels.add(accessorStore.getContext(a.getChannelId()).getChannel());
        });
        return channels;
    }

    @Override
    public List<Accessor> getTopicNames(String topicFromMsg) {
        List<Accessor> result = new ArrayList<>();
        if ( StringUtils.containsAny(topicFromMsg, "+", "#") ) {
            try {
                throw new Exception("无效的主题名：" + topicFromMsg + ",因为它包含了无效的通配符");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        List<Topic> topicList = topicRepository.findAll();
        topicList.stream().forEach(t -> {
            if ( StringUtils.isNotBlank(t.getTopicName()) ) {
                String regex = StringUtils.replace(t.getTopicName(), "+", ".");
                regex = StringUtils.replace(regex, "#", ".*");
                boolean isMatch = Pattern.matches(regex, topicFromMsg);
                if ( isMatch ) {
                    result.addAll(t.getAccessors());
                }
            }
        });
        return result;
    }

    @Override
    public Accessor subTopic(Channel channel, String topic) {
        Accessor accessor = accessorRepository.findByChannelId(channel.id().asShortText());
        accessor.getTopicName().add(topic);
        accessorRepository.saveAndFlush(accessor);
        return accessor;
    }

    @Override
    public Accessor unSubTopic(Channel channel, List<String> topics) {
        Accessor accessor = accessorRepository.findByChannelId(channel.id().asShortText());
        Optional.ofNullable(accessor).ifPresent(a -> {
            accessor.getTopicName().removeAll(topics);
            accessorRepository.saveAndFlush(a);
        });
        topics.forEach(t -> {
            Optional.ofNullable(topicRepository.findByTopicName(t)).ifPresent(topic -> {
                topic.ifPresent(topicBean -> {
                    topicBean.getAccessors().remove(accessor);
                    topicRepository.saveAndFlush(topicBean);
                });
            });
        });
        return accessor;
    }

}
