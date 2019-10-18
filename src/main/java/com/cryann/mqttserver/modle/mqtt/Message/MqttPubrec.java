package com.cryann.mqttserver.modle.mqtt.Message;

import io.netty.handler.codec.mqtt.MqttFixedHeader;
import io.netty.handler.codec.mqtt.MqttMessage;

/**
 * @author cRyann
 * @date 2018/12/24 0024 09:04
 * @description:
 */
public class MqttPubrec extends MqttMessage {
    public MqttPubrec(MqttFixedHeader mqttFixedHeader, Object variableHeader) {
        super(mqttFixedHeader, variableHeader);
    }

}
