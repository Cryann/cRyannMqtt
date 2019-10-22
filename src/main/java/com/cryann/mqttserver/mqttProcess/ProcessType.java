package com.cryann.mqttserver.mqttProcess;

import io.netty.handler.codec.mqtt.MqttMessageType;

import java.lang.annotation.*;

/**
 * @author: cRyann
 * @date: 2019/10/20 9:37
 * @description: 定义消息处理类型
 **/
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
@Inherited
public @interface ProcessType {
    MqttMessageType value();
}
