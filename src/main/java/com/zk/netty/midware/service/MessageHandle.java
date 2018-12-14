package com.zk.netty.midware.service;

import io.netty.channel.ChannelHandlerContext;
import org.springframework.stereotype.Service;

/**
 * @author cRyann
 * @date 2018/12/12 0012 14:45
 * @description:
 */
@Service
public interface MessageHandle {
    void handle(ChannelHandlerContext ctx, Object msg);
}
