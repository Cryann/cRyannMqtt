package com.cryann.mqttserver.modle.mqtt.Message;

import io.netty.handler.codec.mqtt.MqttFixedHeader;
import io.netty.handler.codec.mqtt.MqttMessage;

/**
 * @author cRyann
 * @date 2018/12/14 0014 14:35
 * @description:
 */
public class MqttPingRes extends MqttMessage {

    public MqttPingRes(MqttFixedHeader mqttFixedHeader) {
        super(mqttFixedHeader);
    }
}
