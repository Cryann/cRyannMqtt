package com.zk.netty.midware.service.Impl;

import com.zk.netty.midware.service.MessageHandle;
import io.netty.channel.ChannelHandlerContext;
import org.springframework.stereotype.Component;

/**
 * @author cRyann
 * @date 2018/12/12 0012 14:49
 * @description:
 */
@Component
public class MessageHandleImpl implements MessageHandle {
    @Override
    public void handle(ChannelHandlerContext ctx, Object msg) {
        // TODO 更加 ctx 获取消息需要到底的主题
        String channelId = ctx.channel().id().asLongText();


    }
}
