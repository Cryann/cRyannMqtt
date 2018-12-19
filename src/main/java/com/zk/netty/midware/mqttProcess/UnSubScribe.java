package com.zk.netty.midware.mqttProcess;

import io.netty.channel.Channel;
import io.netty.handler.codec.mqtt.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * @author cRyann
 * @date 2018/12/19 0019 10:26
 * @description:
 */
@Component("processUnSubScribe")
@Slf4j
public class UnSubScribe implements BasicProcess<MqttUnsubscribeMessage> {

    @Override
    public void process(Channel ctx, MqttUnsubscribeMessage msg) {
        log.info("Process Action : [{}]", this.getClass().getSimpleName());
        // TODO 处理

        MqttFixedHeader fixedHeader = new MqttFixedHeader(MqttMessageType.UNSUBACK, false, msg.fixedHeader().qosLevel(), false, 0);
        MqttMessageIdVariableHeader variableHeader = MqttMessageIdVariableHeader.from(msg.variableHeader().messageId());
        MqttUnsubAckMessage unsubAckMessage = new MqttUnsubAckMessage(fixedHeader, variableHeader);
        ctx.writeAndFlush(unsubAckMessage);
    }
}
