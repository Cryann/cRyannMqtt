package com.zk.netty.midware.modle;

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
    private String topicFilter;
    private String permission;

    @ManyToMany(cascade={CascadeType.REFRESH, CascadeType.MERGE}, fetch= FetchType.EAGER)
    private Set<Accessor> accessors = new HashSet<>();

}
