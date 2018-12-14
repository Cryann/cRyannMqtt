package com.zk.netty.midware.modle;

import io.netty.channel.ChannelHandlerContext;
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
    private Map<String, ChannelHandlerContext> map = new Hashtable<>();

    private ChannelPool() {
    }

    public static ChannelPool instance() {
        if (contextPool == null) {
            contextPool = new ChannelPool();
        }
        return contextPool;
    }

    public void addContext(ChannelHandlerContext context) {
        if (context != null) {
            log.info("Add Accessor [{}]", context.channel().id().asLongText());
            map.put(context.channel().id().asLongText(), context);
        }
    }

    public void delContext(ChannelHandlerContext context) {
        if (context != null) {
            log.info("Add Accessor [{}]", context.channel().id().asLongText());
            map.remove(context.channel().id().asLongText(), context);
        }
    }

    public void delContext(String key) {
        map.remove(key);
    }

    public ChannelHandlerContext getContext(String key) {
        return map.get(key);
    }

}
