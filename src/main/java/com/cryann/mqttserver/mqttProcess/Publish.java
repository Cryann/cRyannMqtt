package com.cryann.mqttserver.mqttProcess;

import com.cryann.mqttserver.exception.MqttException;
import com.cryann.mqttserver.service.MqttSubject;
import com.cryann.mqttserver.service.MsgStoreService;
import io.netty.channel.Channel;
import io.netty.handler.codec.mqtt.MqttMessageType;
import io.netty.handler.codec.mqtt.MqttPublishMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author cRyann
 * @date 2018/12/20 0020 14:39
 * @description:
 */
@Component
@Slf4j
@ProcessType(MqttMessageType.PUBLISH)
public class Publish implements BasicProcess<MqttPublishMessage> {
    @Autowired
    MqttSubject mqttSubject;
    @Autowired
    MsgStoreService msgStoreService;

    @Override
    public void process(Channel ctx, MqttPublishMessage message) throws MqttException {

        switch (message.fixedHeader().qosLevel()) {
            // Qos=0
            case AT_MOST_ONCE:
                mqttSubject.publicSub(message);
                break;
            // Qos=1
            case AT_LEAST_ONCE:
                //保存
                msgStoreService.storeMsg(ctx, message);
                //发送
                mqttSubject.publicSub(message);
                //应答
                mqttSubject.pubAck(ctx, message);
                break;
            // Qos=2
            case EXACTLY_ONCE:
                //保存
                msgStoreService.storeMsg(ctx, message);
                //PUBREC返回
                mqttSubject.pubrec(ctx, message);
                //MARK 另类处理PUBREL
                //MARK 另类发送PUBLISH
                //MARK 另类处理PUBCOMP
                //MARK 另类处理PUBREC
                //MARK 另类处理PUBCOMP
                break;
            default:
                break;
        }

    }
}
