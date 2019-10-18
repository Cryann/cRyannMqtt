package com.cryann.mqttserver.modle.mqtt.Message;

import io.netty.handler.codec.mqtt.MqttFixedHeader;
import io.netty.handler.codec.mqtt.MqttMessage;

/**
 * @author cRyann
 * @date 2018/12/18 0018 11:41
 * @description:
 */
public class DisConnectRes extends MqttMessage {

    public DisConnectRes(MqttFixedHeader mqttFixedHeader) {
        super(mqttFixedHeader);
    }
}
