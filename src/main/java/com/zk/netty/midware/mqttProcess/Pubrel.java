package com.zk.netty.midware.mqttProcess;

import com.zk.netty.midware.modle.MqttMessageStore;
import com.zk.netty.midware.modle.MqttSendMessage;
import com.zk.netty.midware.service.MqttSubject;
import com.zk.netty.midware.service.MsgStoreService;
import io.netty.channel.Channel;
import io.netty.handler.codec.mqtt.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Queue;

/**
 * @author cRyann
 * @date 2018/12/24 0024 09:44
 * @description: 另类处理PUBREL
 * //TODO 发送PUBLISH
 * //TODO 处理PUBCOMP
 */
@Component("processPubrel")
@Slf4j
public class Pubrel implements BasicProcess<MqttMessage> {
    @Autowired
    MqttSubject mqttSubject;
    @Autowired
    MsgStoreService msgStoreService;

    @Override
    public void process(Channel ctx, MqttMessage message) {
        log.info("Process Action : [{}]", this.getClass().getSimpleName());

        // 获取Publish的message
        MqttMessageIdVariableHeader header = (MqttMessageIdVariableHeader) message.variableHeader();
        Queue queue = MqttMessageStore.instance().getMq(ctx.id().asShortText());
        MqttSendMessage msg = msgStoreService.peekMsg(ctx);
        // 发送PUBLISH
        mqttSubject.publicSub(msg);

        // 应答 处理PUBCOMP
        MqttFixedHeader fixedHeader = new MqttFixedHeader(MqttMessageType.PUBCOMP, false, message.fixedHeader().qosLevel(), false, 2);
        MqttMessageIdVariableHeader variableHeader = MqttMessageIdVariableHeader.from(header.messageId());
        MqttMessage pubAck = MqttMessageFactory.newMessage(fixedHeader, variableHeader, null);
        log.error(pubAck.toString());
        ctx.writeAndFlush(pubAck);

    }
}
