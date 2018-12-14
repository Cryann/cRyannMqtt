package com.zk.netty.midware.repository;

import com.zk.netty.midware.modle.Accessor;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author cRyann
 * @date 2018/12/6 0006 17:22
 * @description:
 */
public interface AccessorRepository extends JpaRepository<Accessor, String> {
    Accessor findByChannelId(String channelId);

}
