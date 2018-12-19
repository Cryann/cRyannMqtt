package com.zk.netty.midware.mqttProcess;

import com.zk.netty.midware.modle.mqtt.Message.MqttPingRes;
import io.netty.channel.Channel;
import io.netty.handler.codec.mqtt.MqttFixedHeader;
import io.netty.handler.codec.mqtt.MqttMessage;
import io.netty.handler.codec.mqtt.MqttMessageType;
import io.netty.handler.codec.mqtt.MqttQoS;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * @author cRyann
 * @date 2018/12/18 0018 11:17
 * @description:
 */
@Component("processDisConnect")
@Slf4j
public class DisConnect implements BasicProcess<MqttMessage> {
    @Override
    public void process(Channel ctx, MqttMessage msg) {
        log.info("Process Action : [{}]", this.getClass().getSimpleName());

        MqttFixedHeader mqttFixedHeader = new MqttFixedHeader(MqttMessageType.DISCONNECT, false, msg.fixedHeader().qosLevel(), false, 0);
        MqttPingRes mqttPingRes = new MqttPingRes(mqttFixedHeader);

        ctx.writeAndFlush(mqttPingRes);
    }
}
