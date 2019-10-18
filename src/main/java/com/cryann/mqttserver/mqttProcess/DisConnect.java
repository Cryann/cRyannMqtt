package com.cryann.mqttserver.mqttProcess;

import com.cryann.mqttserver.modle.mqtt.Message.MqttPingRes;
import com.cryann.mqttserver.service.MqttAccessor;
import io.netty.channel.Channel;
import io.netty.handler.codec.mqtt.MqttFixedHeader;
import io.netty.handler.codec.mqtt.MqttMessage;
import io.netty.handler.codec.mqtt.MqttMessageType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author cRyann
 * @date 2018/12/18 0018 11:17
 * @description:
 */
@Component("processDisConnect")
@Slf4j
public class DisConnect implements BasicProcess<MqttMessage> {
    @Autowired
    MqttAccessor mqttAccessor;

    @Override
    public void process(Channel ctx, MqttMessage msg) {
        log.info("Process Action : [{}]", this.getClass().getSimpleName());

        MqttFixedHeader mqttFixedHeader = new MqttFixedHeader(MqttMessageType.DISCONNECT, false, msg.fixedHeader().qosLevel(), false, 0);
        MqttPingRes mqttPingRes = new MqttPingRes(mqttFixedHeader);
        mqttAccessor.delAccessor(ctx);
        ctx.writeAndFlush(mqttPingRes);
    }
}
