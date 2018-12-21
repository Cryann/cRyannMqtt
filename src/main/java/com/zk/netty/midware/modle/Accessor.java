package com.zk.netty.midware.modle;

import io.netty.channel.Channel;
import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Transient;
import java.util.Set;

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

    protected String topicFilter;

    @Transient
    protected Channel channel;


}
