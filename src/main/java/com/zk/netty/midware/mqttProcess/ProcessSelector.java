package com.zk.netty.midware.mqttProcess;

import io.netty.handler.codec.mqtt.MqttMessage;
import io.netty.handler.codec.mqtt.MqttMessageType;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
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

    public BasicProcess getProvess(Object object) {
        MqttMessage mqttMessage = (MqttMessage) object;
        String processName = SelectorMapper.getProcessName(mqttMessage.fixedHeader().messageType());
        log.info("GET Process :[{}]", processName);
        if (processMap != null) {
            return processMap.get(processName);
        }
        return null;
    }


    public enum SelectorMapper {
        CONNECT     (MqttMessageType.CONNECT    ,       "processConnect"),
        CONNACK     (MqttMessageType.CONNACK    ,       "processConnect"),
        PUBLISH     (MqttMessageType.PUBLISH    ,       "processConnect"),
        PUBACK      (MqttMessageType.PUBACK     ,       "processConnect"),
        PUBREC      (MqttMessageType.PUBREC     ,       "processConnect"),
        PUBREL      (MqttMessageType.PUBREL     ,       "processConnect"),
        PUBCOMP     (MqttMessageType.PUBCOMP    ,       "processConnect"),
        SUBSCRIBE   (MqttMessageType.SUBSCRIBE  ,       "processConnect"),
        SUBACK      (MqttMessageType.SUBACK     ,       "processConnect"),
        UNSUBSCRIBE (MqttMessageType.UNSUBSCRIBE,       "processConnect"),
        UNSUBACK    (MqttMessageType.UNSUBACK   ,       "processConnect"),
        PINGREQ     (MqttMessageType.PINGREQ    ,       "processConnect"),
        PINGRESP    (MqttMessageType.PINGRESP   ,       "processConnect"),
        DISCONNECT  (MqttMessageType.DISCONNECT ,       "processConnect");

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
