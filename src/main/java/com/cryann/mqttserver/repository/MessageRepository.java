package com.cryann.mqttserver.repository;

import com.cryann.mqttserver.modle.MqttSendMessage;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author cRyann
 * @date 2018/12/6 0006 17:22
 * @description:
 */
public interface MessageRepository extends JpaRepository<MqttSendMessage, String> {
}
