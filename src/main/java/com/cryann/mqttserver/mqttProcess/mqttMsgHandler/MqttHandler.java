package com.cryann.mqttserver.mqttProcess.mqttMsgHandler;

import io.netty.handler.codec.mqtt.MqttMessage;
import io.netty.handler.codec.mqtt.MqttMessageType;

import java.util.Set;

/**
 * @author cRyann
 * @date 2018/12/28 0028 15:16
 * @description:
 */

public abstract class MqttHandler {
    private MqttHandler nextHandler;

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

    public void setPrevious(MqttHandler _handler) {
        this.nextHandler = _handler;
    }

    public void setNext(MqttHandler _handler) {
        this.nextHandler = _handler;
    }

    protected abstract Set<MqttMessageType> handlerType();

    protected abstract boolean checkMsg(MqttMessage request);
}
