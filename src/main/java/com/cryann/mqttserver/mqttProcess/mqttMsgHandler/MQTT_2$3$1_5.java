package com.cryann.mqttserver.mqttProcess.mqttMsgHandler;

import com.cryann.mqttserver.exception.MqttException;
import io.netty.handler.codec.mqtt.MqttMessage;
import io.netty.handler.codec.mqtt.MqttMessageType;
import io.netty.handler.codec.mqtt.MqttPublishVariableHeader;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

/**
 * @author cRyann
 * @date 2018/12/28 0028 15:31
 * @description: [MQTT-2.3.1-5] QoS 设置为 0 的 PUBLISH 报文不能包含报文标识符。
 */
@Component
public class MQTT_2$3$1_5 extends AbstractMqttHandler {

    @Override
    protected Set<MqttMessageType> handlerType() {
        Set<MqttMessageType> set = new HashSet<>();
        set.add(MqttMessageType.PUBLISH);
        return set;
    }

    @Override
    protected boolean checkMsg(MqttMessage request) {
        MqttPublishVariableHeader variableHeader = (MqttPublishVariableHeader) request.variableHeader();
        if ( variableHeader.packetId() > 0 ) {
            throw new MqttException("[MQTT-2.3.1-5] QoS 设置为 0 的 PUBLISH 报文不能包含报文标识符.");
        }
        return true;
    }
}
