package com.zk.netty.midware.controller;

import com.zk.netty.midware.modle.Accessor;

/**
 * @author cRyann
 * @date 2018/12/11 0011 15:47
 * @description:
 */
public interface SubscribeTopics {
    boolean subscribe(Accessor accessor, String... topics);
}
