package com.zk.netty.midware.config;

import com.zk.netty.midware.mqttProcess.ProcessSelector;
import com.zk.netty.midware.service.MessageHandle;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.net.InetAddress;

/**
 * @author cRyann
 * @date 2018/12/4 0004 17:40
 * @description:
 */
@Component
@ChannelHandler.Sharable
@Slf4j
public class NettyServerHandler extends SimpleChannelInboundHandler {

    //    @Autowired
//    RegisteredClient registeredClient;
    @Autowired
    MessageHandle messageHandle;

    @Override
    public void channelActive(ChannelHandlerContext ctx) throws Exception {
        ctx.channel().writeAndFlush("Welcome to " + InetAddress.getLocalHost().getHostName() + " service!");
//        registeredClient.registered(ctx);
        super.channelActive(ctx);
    }


    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        cause.printStackTrace();
//        registeredClient.unRegistered(ctx);
        ctx.close();
    }

    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        log.warn("Channel is disconnected");
//        registeredClient.unRegistered(ctx);
        super.channelInactive(ctx);
    }

    @Autowired
    ProcessSelector processSelector;

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, Object msg) throws Exception {
        log.info("server Rec msg:[{}]", msg);
//        MqttMessage mqttMessage = (MqttMessage) msg;
        processSelector.getProvess(msg).process(ctx.channel(), msg);
//        messageHandle.handle(ctx, msg);
//        ctx.channel().writeAndFlush("Your msg is:" + msg);
    }
}
