package com.zk.netty.midware.modle;

import io.netty.channel.Channel;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.util.Hashtable;
import java.util.Map;

/**
 * @author cRyann
 * @date 2018/12/6 0006 15:34
 * @description:
 */
@Data
@Slf4j
public class ChannelPool {

    private static ChannelPool contextPool = null;
    private Map<String, Channel> map = new Hashtable<>();

    private ChannelPool() {
    }

    public static ChannelPool instance() {
        if (contextPool == null) {
            contextPool = new ChannelPool();
        }
        return contextPool;
    }

    public void addContext(Channel channel) {
        if (channel != null) {
            log.info("Add Accessor [{}]", channel.id().asLongText());
            map.put(channel.id().asLongText(), channel);
        }
    }

    public void delContext(Channel channel) {
        if (channel != null) {
            log.info("Add Accessor [{}]", channel.id().asLongText());
            map.remove(channel.id().asLongText(), channel);
        }
    }

    public void delContext(String key) {
        map.remove(key);
    }

    public Channel getContext(String key) {
        return map.get(key);
    }

}
