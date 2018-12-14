package com.zk.netty.midware.repository;

import com.zk.netty.midware.modle.Accessor;
import com.zk.netty.midware.modle.Topic;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author cRyann
 * @date 2018/12/6 0006 17:22
 * @description:
 */
public interface TopicRepository extends JpaRepository<Topic, String> {
    Topic findByUrlContains(String url);
}
