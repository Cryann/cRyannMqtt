package com.zk.netty.midware.modle;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;

/**
 * @author cRyann
 * @date 2018/12/11 0011 14:59
 * @description:
 */
@Entity
@Data
public class Topic {
    @Id
    @GenericGenerator(name = "idGenerator", strategy = "uuid")
    @GeneratedValue(generator = "idGenerator")
    private String id;
    private String url;
    private String permission;

    @ManyToOne
    @JoinColumn(name = "accessor_id")
    private Accessor accessor;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "topic")
    private List<Message> messages;
}
