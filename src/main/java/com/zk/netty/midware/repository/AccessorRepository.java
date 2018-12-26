package com.zk.netty.midware.repository;

import com.zk.netty.midware.modle.Accessor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author cRyann
 * @date 2018/12/6 0006 17:22
 * @description:
 */
public interface AccessorRepository extends JpaRepository<Accessor, String>, CrudRepository<Accessor, String> {
    Accessor findByChannelId(String channelId);

    @Query(value = "select * from accessor a where a.topic_name=?1", nativeQuery = true)
    List<Accessor> findByTopicName(String topicName);
}
