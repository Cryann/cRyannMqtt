package com.zk.netty.midware.service.Impl;

import com.zk.netty.midware.modle.Accessor;
import com.zk.netty.midware.modle.ChannelPool;
import com.zk.netty.midware.repository.AccessorRepository;
import com.zk.netty.midware.repository.TopicRepository;
import com.zk.netty.midware.service.MqttAccessor;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.handler.codec.mqtt.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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
    public boolean sendMsg(String topicFilter, MqttPublishMessage mqttMessage) {
        List<Channel> channels = getAccessor(topicFilter);
        for (Channel channel : channels){
            int remainLen = mqttMessage.fixedHeader().remainingLength();
//            MqttFixedHeader fixedHeader = new MqttFixedHeader(MqttMessageType.PUBLISH,false,MqttQoS.AT_LEAST_ONCE,false,remainLen);
//            MqttPublishVariableHeader variableHeader = new MqttPublishVariableHeader(topicFilter,mqttMessage.) ;
//            ByteBuf payload = mqttMessage.payload();
//            MqttPublishMessage mqttPublishMessage = new MqttPublishMessage(fixedHeader,variableHeader,payload);
            ByteBuf byteBuf = mqttMessage.content();
            byteBuf.retain();
            channel.writeAndFlush(mqttMessage);
        }
//        channels.stream().forEach(c -> c.writeAndFlush(mqttMessage));
        return true;
    }

    @Override
    public boolean addAccessor(Channel channel, MqttConnectMessage message) {
        String id = channel.id().asLongText();
        Accessor accessor = accessorRepository.findByChannelId(id);
        if (accessor == null) {
            accessor = new Accessor();
            accessor.setChannelId(id);
            accessor.setAccessorName(message.payload().userName());
            accessor.setAccessorIp(channel.remoteAddress().toString());
            accessor.setActiveTime(System.currentTimeMillis());
            accessorRepository.save(accessor);
            ChannelPool.instance().addContext(channel);
            return true;
        }
        return false;
    }

    @Override
    public boolean delAccessor(Channel channel) {
        String id = channel.id().asLongText();
        Accessor accessor = accessorRepository.findByChannelId(id);
        if (accessor != null) {
            accessorRepository.delete(accessor);
            ChannelPool.instance().delContext(channel);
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
        Set<Accessor> accessors = topicRepository.findByTopicFilter(topicFilter).get().getAccessors();
        accessors.stream().forEach(a -> {
            a.setChannel(ChannelPool.instance().getContext(a.getChannelId()));
            channels.add(ChannelPool.instance().getContext(a.getChannelId()));
        });
        //TODO 根据topic 获取Acc
        // 根据Access 获取Channel
        return channels;
    }
}
