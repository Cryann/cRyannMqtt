package com.zk.netty.midware.mqttProcess;

import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;

/**
 * @author cRyann
 * @date 2018/12/14 0014 11:27
 * @description:
 */
public interface BasicProcess<T> {
    void process(Channel ctx, T t);
}
