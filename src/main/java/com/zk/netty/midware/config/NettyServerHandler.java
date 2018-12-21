package com.zk.netty.midware.config;

import com.zk.netty.midware.mqttProcess.BasicProcess;
import com.zk.netty.midware.mqttProcess.ProcessSelector;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.mqtt.MqttFixedHeader;
import io.netty.handler.codec.mqtt.MqttMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * @author cRyann
 * @date 2018/12/4 0004 17:40
 * @description:
 */
@Component
@ChannelHandler.Sharable
@Slf4j
public class NettyServerHandler extends SimpleChannelInboundHandler {

    @Autowired
    ProcessSelector processSelector;

    @Override
    public void channelActive(ChannelHandlerContext ctx) throws Exception {
        log.info("ChannelActive from [{}]", ctx.channel().remoteAddress());
//        ctx.channel().writeAndFlush("Welcome to " + InetAddress.getLocalHost().getHostName() + " service!");
        super.channelActive(ctx);
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        cause.printStackTrace();
        ctx.close();
    }

    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        log.warn("Channel is disconnected");
        super.channelInactive(ctx);
    }

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, Object msg) throws Exception {
        log.info("server Rec msg:[{}]", msg);
        MqttFixedHeader fixedHeader = ((MqttMessage) msg).fixedHeader();
        if (fixedHeader == null) {
            return;
        } else {
            BasicProcess process = processSelector.getProvess(fixedHeader);
            Optional.of(process).ifPresent(t -> t.process(ctx.channel(), msg));
        }
    }
}
