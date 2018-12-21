package com.zk.netty.midware.service.Impl;

import com.zk.netty.midware.modle.Accessor;
import com.zk.netty.midware.modle.Topic;
import com.zk.netty.midware.repository.AccessorRepository;
import com.zk.netty.midware.repository.TopicRepository;
import com.zk.netty.midware.service.MqttAccessor;
import com.zk.netty.midware.service.MqttSubject;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.handler.codec.mqtt.MqttPublishMessage;
import io.netty.handler.codec.mqtt.MqttSubscribeMessage;
import io.netty.handler.codec.mqtt.MqttTopicSubscription;
import io.netty.handler.codec.mqtt.MqttUnsubscribeMessage;
import lombok.extern.slf4j.Slf4j;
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
            Topic t = topicRepository.findByTopicFilter(topic.topicName()).orElse(new Topic());
            t.setTopicFilter(topic.topicName());
            Accessor accessor = accessorRepository.findByChannelId(ctx.id().asLongText());
            t.getAccessors().add(accessor);
            topicRepository.saveAndFlush(t);
        });
        return true;
    }

    @Override
    public boolean delSubject(Channel ctx, MqttUnsubscribeMessage msg) {
        List<String> list = msg.payload().topics();
        log.error(Arrays.toString(list.toArray()));
        list.stream().forEach(topic -> {
            Topic t = topicRepository.findByTopicFilter(topic).orElse(new Topic());
            Accessor accessor = accessorRepository.findByChannelId(ctx.id().asLongText());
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
    public boolean publicSub(MqttPublishMessage mqttMessage) {
        return mqttAccessor.sendMsg(mqttMessage.variableHeader().topicName(), mqttMessage);
    }
}
