package com.cryann.mqttserver.modle;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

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
    private String topicName;
    private String permission;

    /**
     * 子
     */
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "son_id")
    private Set<Topic> children = new HashSet<>();

    @ManyToMany(cascade = {CascadeType.REFRESH, CascadeType.MERGE}, fetch = FetchType.EAGER)
    private Set<Accessor> accessors = new HashSet<>();

}
