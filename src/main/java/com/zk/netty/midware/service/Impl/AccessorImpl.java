package com.zk.netty.midware.service.Impl;

import com.zk.netty.midware.modle.Accessor;
import com.zk.netty.midware.modle.AccessorStore;
import com.zk.netty.midware.modle.MqttSendMessage;
import com.zk.netty.midware.repository.AccessorRepository;
import com.zk.netty.midware.repository.TopicRepository;
import com.zk.netty.midware.service.MqttAccessor;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.handler.codec.mqtt.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @author cRyann
 * @date 2018/12/20 0020 10:24
 * @description:
 */
@Slf4j
@Service("mqttAccessor")
public class AccessorImpl implements MqttAccessor {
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
        if (accessor == null) {
            accessor = new Accessor();
            accessor.setChannelId(id);
            accessor.setAccessorName(message.payload().userName());
            accessor.setAccessorIp(channel.remoteAddress().toString());
            accessor.setActiveTime(System.currentTimeMillis());
            accessor.setChannel(channel);
            accessorRepository.save(accessor);
            AccessorStore.instance().addContext(accessor);
            return true;
        }
        return false;
    }

    @Override
    public boolean delAccessor(Channel channel) {
        String id = channel.id().asShortText();
        Accessor accessor = accessorRepository.findByChannelId(id);
        if (accessor != null) {
            accessorRepository.delete(accessor);
            AccessorStore.instance().delContext(accessor);
            return true;
        }
        return false;
    }

    @Override
    public Accessor getAccessor(Accessor accessor) {
        return null;
    }

    @Override
    public List<Channel> getAccessor(String topicFilter) {
        List<Channel> channels = new ArrayList<>();
        // TODO 根据Access 获取Channel
        topicRepository.findByTopicName(topicFilter).ifPresent(o -> {
            Set<Accessor> accessors = o.getAccessors();
            accessors.stream().forEach(a -> {
                a.setChannel(AccessorStore.instance().getContext(a.getChannelId()).getChannel());
                channels.add(AccessorStore.instance().getContext(a.getChannelId()).getChannel());
            });
        });

        return channels;
    }
//TODO

    public Set<String> getTopicNames(String topicFromMsg) throws Exception {
        Set<String> result = new HashSet<>();
        if (StringUtils.containsAny(topicFromMsg, "+", "#")) {
            throw new Exception("无效的主题名：" + topicFromMsg + ",因为它包含了通配符");
        }
        String[] topiic = topicFromMsg.split("/");
        // 根据主题过滤器返回合理的订阅channel



        return result;
    }
}
