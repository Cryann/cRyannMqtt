package com.zk.netty.midware.mqttProcess;

import com.zk.netty.midware.service.Impl.MqttSubjectImpl;
import io.netty.channel.Channel;
import io.netty.handler.codec.mqtt.*;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author cRyann
 * @date 2018/12/19 0019 08:24
 * @description:
 */
@Component("processSubScribe")
@Slf4j
public class SubScribe implements BasicProcess<MqttSubscribeMessage> {

    @Autowired
    MqttSubjectImpl mqttSubject;

    @Override
    public void process(Channel ctx, MqttSubscribeMessage msg) {
        log.info("Process Action : [{}]", this.getClass().getSimpleName());
        // TODO 处理
        mqttSubject.addSubject(ctx,msg);

        List<MqttTopicSubscription> list = msg.payload().topicSubscriptions();
        MqttFixedHeader fixedHeader = new MqttFixedHeader(MqttMessageType.SUBACK, false, MqttQoS.AT_MOST_ONCE, false, 0);
        MqttMessageIdVariableHeader variableHeader = MqttMessageIdVariableHeader.from(msg.variableHeader().messageId());

        int[] integers = list.stream().mapToInt(sub -> sub.qualityOfService().value()).toArray();
//        for (MqttTopicSubscription subscription : list) {
//            payload.grantedQoSLevels().add(subscription.qualityOfService().value());
//        }
        MqttSubAckPayload payload = new MqttSubAckPayload(integers);
        MqttSubAckMessage ackMessage = new MqttSubAckMessage(fixedHeader, variableHeader, payload);
        ctx.writeAndFlush(ackMessage);
    }
}
