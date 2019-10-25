package com.cryann.mqttserver.mqttProcess.mqttMsgHandler;

import io.netty.handler.codec.mqtt.MqttMessage;
import io.netty.handler.codec.mqtt.MqttMessageType;

import java.util.Set;

/**
 * @author cRyann
 * @date 2018/12/28 0028 15:16
 * @description:
 */

public abstract class AbstractMqttHandler {
    private AbstractMqttHandler nextHandler;

    public final boolean handleMessage(MqttMessage request) {
        boolean response = false;
        Set<MqttMessageType> set = handlerType();

        if ( handlerType().contains(request.fixedHeader().messageType()) ) {
            response = this.checkMsg(request);
            if ( this.nextHandler != null ) {
                response = this.nextHandler.handleMessage(request);
            } else {
                response = true;
            }
        }
        return response;
    }

    public void setPrevious(AbstractMqttHandler handler) {
        this.nextHandler = handler;
    }

    public void setNext(AbstractMqttHandler handler) {
        this.nextHandler = handler;
    }

    /**
     * 抽象处理器处理的消息范围
     *
     *@return 消息类型列表
     */
    protected abstract Set<MqttMessageType> handlerType();

    /**
     * 抽象处理器处理的动作
     *
     *@param  request 消息体
     *@return 是否
     */
    protected abstract boolean checkMsg(MqttMessage request);
}
