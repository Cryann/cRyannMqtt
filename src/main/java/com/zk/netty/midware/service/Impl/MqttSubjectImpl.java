package com.zk.netty.midware.service.Impl;

import com.zk.netty.midware.modle.Accessor;
import com.zk.netty.midware.modle.MqttSendMessage;
import com.zk.netty.midware.modle.Topic;
import com.zk.netty.midware.repository.AccessorRepository;
import com.zk.netty.midware.repository.TopicRepository;
import com.zk.netty.midware.service.MqttAccessor;
import com.zk.netty.midware.service.MqttSubject;
import io.netty.channel.Channel;
import io.netty.handler.codec.mqtt.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

/**
 * @author cRyann
 * @date 2018/12/20 0020 10:25
 * @description:
 */
@Slf4j
@Service("mqttSubject")
public class MqttSubjectImpl implements MqttSubject {

    @Autowired
    AccessorRepository accessorRepository;
    @Autowired
    TopicRepository topicRepository;
    @Autowired
    MqttAccessor mqttAccessor;

    @Override
    public boolean addSubject(Channel ctx, MqttSubscribeMessage msg) {
        List<MqttTopicSubscription> list = msg.payload().topicSubscriptions();
        list.stream().forEach(topic -> {
            Topic t = topicRepository.findByTopicName(topic.topicName()).orElse(new Topic());
            t.setTopicName(topic.topicName());
            Accessor accessor = accessorRepository.findByChannelId(ctx.id().asShortText());
            accessor.setTopicName(StringUtils.isNoneBlank(accessor.getTopicName()) ? accessor.getTopicName() + "," + topic.topicName() : topic.topicName());
            t.getAccessors().add(accessor);
            topicRepository.saveAndFlush(t);
        });
        return true;
    }

    @Override
    public boolean delSubject(Channel ctx, MqttUnsubscribeMessage msg) {
        List<String> list = msg.payload().topics();
        log.info(Arrays.toString(list.toArray()));
        list.stream().forEach(topic -> {
            Topic t = topicRepository.findByTopicName(topic).orElse(new Topic());
            Accessor accessor = accessorRepository.findByChannelId(ctx.id().asShortText());
            t.getAccessors().remove(accessor);
            topicRepository.saveAndFlush(t);
        });
        return true;
    }

    @Override
    public boolean addObserver(MqttAccessor accessor) {
        return false;
    }

    @Override
    public boolean delObserver(MqttAccessor accessor) {
        return false;
    }

    @Override
    public boolean publicSub(Object mqttMessage) {
        if (mqttMessage instanceof MqttSendMessage) {
            mqttAccessor.sendMsg((MqttSendMessage) mqttMessage);
            return true;
        }
        if (mqttMessage instanceof MqttPublishMessage) {
            MqttPublishMessage msg = (MqttPublishMessage) mqttMessage;
            List<Channel> channels = mqttAccessor.getAccessor(msg.variableHeader().topicName());
            for (Channel channel : channels) {
                channel.writeAndFlush(msg.retain());
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean pubAck(Channel ctx, MqttPublishMessage message) {
        MqttFixedHeader fixedHeader = new MqttFixedHeader(MqttMessageType.PUBACK, false, MqttQoS.AT_LEAST_ONCE, false, 2);
        MqttMessageIdVariableHeader variableHeader = MqttMessageIdVariableHeader.from(message.variableHeader().packetId());
        MqttMessage mqttMessage = MqttMessageFactory.newMessage(fixedHeader, variableHeader, null);
        ctx.writeAndFlush(mqttMessage);
        return true;
    }

    @Override
    public boolean pubrec(Channel ctx, MqttPublishMessage message) {

        MqttFixedHeader fixedHeader = new MqttFixedHeader(MqttMessageType.PUBREC, false, MqttQoS.AT_MOST_ONCE, false, 2);
        MqttMessageIdVariableHeader variableHeader = MqttMessageIdVariableHeader.from(message.variableHeader().packetId());
        MqttMessage msg = MqttMessageFactory.newMessage(fixedHeader, variableHeader, null);
        log.info("SENT:[{}]", msg);
        ctx.writeAndFlush(msg);
        return false;
    }
}
