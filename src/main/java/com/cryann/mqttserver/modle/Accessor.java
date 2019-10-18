package com.cryann.mqttserver.modle;

import io.netty.channel.Channel;
import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;

/**
 * @author cRyann
 * @date 2018/12/6 0006 15:34
 * @description:
 */
@Data
@Entity
public class Accessor {

    @Id
    @GenericGenerator(name = "idGenerator", strategy = "uuid")
    @GeneratedValue(generator = "idGenerator")
    protected String id;

    protected String accessorName;

    protected String accessorIp;

    protected String channelId;

    protected Long activeTime;

    @ElementCollection(fetch = FetchType.EAGER)
    protected Set<String> topicName ;

    @Transient
    protected Channel channel;


}
