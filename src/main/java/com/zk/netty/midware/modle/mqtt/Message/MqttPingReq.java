package com.zk.netty.midware.modle.mqtt.Message;

import io.netty.handler.codec.mqtt.MqttFixedHeader;
import io.netty.handler.codec.mqtt.MqttMessage;

/**
 * @author cRyann
 * @date 2018/12/14 0014 14:35
 * @description:
 */

public class MqttPingReq extends MqttMessage {
    public MqttPingReq(MqttFixedHeader mqttFixedHeader, Object variableHeader, Object payload) {
        super(mqttFixedHeader, variableHeader, payload);
    }
}
