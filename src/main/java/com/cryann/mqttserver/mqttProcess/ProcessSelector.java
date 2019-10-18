package com.cryann.mqttserver.mqttProcess;

import io.netty.handler.codec.mqtt.MqttFixedHeader;
import io.netty.handler.codec.mqtt.MqttMessageType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * @author cRyann
 * @date 2018/12/14 0014 11:34
 * @description:
 */
@Component
@Slf4j
public class ProcessSelector {

    @Autowired
    Map<String, BasicProcess> processMap;

    public BasicProcess getProvess(MqttFixedHeader fixedHeader) {
        if (processMap != null && fixedHeader != null) {
            String processName = SelectorMapper.getProcessName(fixedHeader.messageType());
            log.debug("GET Process :[{}]", processName);
            return processMap.get(processName);
        }
        return null;
    }


    public enum SelectorMapper {
        CONNECT(MqttMessageType.CONNECT, "processConnect"),
        CONNACK(MqttMessageType.CONNACK, null),
        PUBLISH(MqttMessageType.PUBLISH, "processPublish"),
        PUBACK(MqttMessageType.PUBACK, "processPuback"),
        PUBREC(MqttMessageType.PUBREC, "processPubrec"),
        PUBREL(MqttMessageType.PUBREL, "processPubrel"),
        PUBCOMP(MqttMessageType.PUBCOMP, "processPubcomp"),
        SUBSCRIBE(MqttMessageType.SUBSCRIBE, "processSubScribe"),
        SUBACK(MqttMessageType.SUBACK, null),
        UNSUBSCRIBE(MqttMessageType.UNSUBSCRIBE, "processUnSubScribe"),
        UNSUBACK(MqttMessageType.UNSUBACK, null),
        PINGREQ(MqttMessageType.PINGREQ, "processPingReq"),
        PINGRESP(MqttMessageType.PINGRESP, null),
        DISCONNECT(MqttMessageType.DISCONNECT, "processDisConnect");

        MqttMessageType messageType;
        String processName;

        SelectorMapper(MqttMessageType messageType, String processName) {
            this.messageType = messageType;
            this.processName = processName;
        }

        public static String getProcessName(MqttMessageType messageType) {
            for (SelectorMapper selectorMapper : SelectorMapper.values()) {
                if (selectorMapper.getMessageType().equals(messageType)) {
                    return selectorMapper.getProcessName();
                }
            }
            return null;
        }

        public MqttMessageType getMessageType() {
            return messageType;
        }

        public void setMessageType(MqttMessageType messageType) {
            this.messageType = messageType;
        }

        public String getProcessName() {
            return processName;
        }

        public void setProcessName(String processName) {
            this.processName = processName;
        }
    }
}
