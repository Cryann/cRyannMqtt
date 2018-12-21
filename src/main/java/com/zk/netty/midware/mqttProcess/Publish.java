package com.zk.netty.midware.mqttProcess;

import com.zk.netty.midware.service.MqttSubject;
import io.netty.channel.Channel;
import io.netty.handler.codec.mqtt.MqttPublishMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author cRyann
 * @date 2018/12/20 0020 14:39
 * @description:
 */
@Component("processPublish")
@Slf4j
public class Publish implements BasicProcess<MqttPublishMessage> {
    @Autowired
    MqttSubject mqttSubject;

    @Override
    public void process(Channel ctx, MqttPublishMessage message) {
        //TODO 协议外/异常检测

        //TODO Qos = 0
        System.err.println(message.variableHeader().packetId());
        switch (message.fixedHeader().qosLevel()) {
            case AT_MOST_ONCE:
                log.info(message.variableHeader().topicName());
                log.info(message.variableHeader().toString());
                // TODO 发送到订阅主题
                mqttSubject.publicSub(message);
            case AT_LEAST_ONCE:
            case EXACTLY_ONCE:
            default:
                return;
        }
        //TODO

    }
}
