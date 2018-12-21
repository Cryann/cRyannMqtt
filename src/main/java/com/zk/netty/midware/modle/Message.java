package com.zk.netty.midware.modle;

import io.netty.handler.codec.mqtt.MqttQoS;
import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

/**
 * @author cRyann
 * @date 2018/12/6 0006 11:58
 * @description:
 */
@Data
@Entity
public class Message {

    @Id
    @GenericGenerator(name = "idGenerator", strategy = "uuid")
    @GeneratedValue(generator = "idGenerator")
    private String id;

    private int dataLen;
    private byte[] data;
    private int crcLen;
    private byte[] crc;
    private MqttQoS Qos;

    private String topicFilter;
}
