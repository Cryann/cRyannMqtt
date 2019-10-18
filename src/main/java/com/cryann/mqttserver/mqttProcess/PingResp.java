package com.cryann.mqttserver.mqttProcess;

import com.cryann.mqttserver.modle.MqttMessageStore;
import com.cryann.mqttserver.modle.MqttSendMessage;
import com.cryann.mqttserver.modle.mqtt.Message.MqttPingRes;
import io.netty.channel.Channel;
import io.netty.handler.codec.mqtt.MqttFixedHeader;
import io.netty.handler.codec.mqtt.MqttMessage;
import io.netty.handler.codec.mqtt.MqttMessageType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Iterator;
import java.util.Map;
import java.util.Queue;

/**
 * @author cRyann
 * @date 2018/12/18 0018 11:17
 * @description:
 */
@Component("processPingReq")
@Slf4j
public class PingResp implements BasicProcess<MqttMessage> {
    @Override
    public void process(Channel ctx, MqttMessage msg) {
        log.info("Process Action : [{}]", this.getClass().getSimpleName());

        MqttFixedHeader mqttFixedHeader = new MqttFixedHeader(MqttMessageType.PINGRESP, false, msg.fixedHeader().qosLevel(), false, 0);

        MqttPingRes mqttPingRes = new MqttPingRes(mqttFixedHeader);
        Map<String, Queue<MqttSendMessage>> map = MqttMessageStore.instance().getMap();
        Iterator<Map.Entry<String, Queue<MqttSendMessage>>> client = map.entrySet().iterator();
        while (client.hasNext()) {
            Map.Entry<String, Queue<MqttSendMessage>> entry = client.next();
//            log.error("Key:[{}] Size:[{}]", entry.getKey(), entry.getValue().size());
        }
        ctx.writeAndFlush(mqttPingRes);
    }
}
