package com.cryann.mqttserver.mqttProcess;

import io.netty.handler.codec.mqtt.MqttMessageType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @author: cRyann
 * @date: 2019/10/20 9:37
 * @description: 定义消息处理类型
 **/
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
public @interface ProcessType {
    MqttMessageType value();
}
