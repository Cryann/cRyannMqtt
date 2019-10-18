package com.cryann.mqttserver.mqttProcess;

import io.netty.channel.Channel;

/**
 * @author cRyann
 * @date 2018/12/14 0014 11:27
 * @description:
 */
public interface BasicProcess<T> {
    void process(Channel ctx, T t);
}
