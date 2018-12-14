package com.zk.netty.midware.modle;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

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

    private short packageType;
    private short serialNo;
    private int dataLen;
    private byte[] data;
    private int crcLen;
    private byte[] crc;

    @ManyToOne
    @JoinColumn(name = "topics_id")
    private Topic topic;
}
