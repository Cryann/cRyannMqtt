package com.zk.netty.midware.service;

import com.zk.netty.midware.modle.Accessor;
import com.zk.netty.midware.modle.MqttSendMessage;
import io.netty.channel.Channel;
import io.netty.handler.codec.mqtt.MqttConnectMessage;

import java.util.List;


/**
 * @author cRyann
 * @date 2018/12/20 0020 10:06
 * @description:
 */
public interface MqttAccessor {

    boolean sendMsg(MqttSendMessage mqttMessage);

    boolean addAccessor(Channel channel, MqttConnectMessage message);

    boolean delAccessor(Channel channel);

    Accessor getAccessor(Accessor accessor);

    List<Channel> getAccessor(String topicName);

    List<Accessor> getTopicNames(String topicFromMsg);

}
