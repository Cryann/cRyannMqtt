package com.zk.netty.midware.mqttProcess;

import com.zk.netty.midware.service.MqttSubject;
import com.zk.netty.midware.service.MsgStoreService;
import io.netty.channel.Channel;
import io.netty.handler.codec.mqtt.MqttPublishMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author cRyann
 * @date 2018/12/20 0020 14:39
 * @description:
 */
@Component("processPublish")
@Slf4j
public class Publish implements BasicProcess<MqttPublishMessage> {
    @Autowired
    MqttSubject mqttSubject;
    @Autowired
    MsgStoreService msgStoreService;

    @Override
    public void process(Channel ctx, MqttPublishMessage message) {
        //TODO 协议外/异常检测
        switch (message.fixedHeader().qosLevel()) {
            case AT_MOST_ONCE:
                // Qos = 0
                mqttSubject.publicSub(message);
                break;
            case AT_LEAST_ONCE:
                // Qos=1
                //保存
                msgStoreService.storeMsg(ctx, message);
                //发送
                mqttSubject.publicSub(message);
                //应答 另类处理
                break;
            case EXACTLY_ONCE:
                // Qos=2
                //保存
                msgStoreService.storeMsg(ctx, message);
                //PUBREC返回
                mqttSubject.pubrec(ctx, message);
                //TODO 另类处理PUBREL
                //TODO 另类发送PUBLISH
                //TODO 另类处理PUBCOMP
                //TODO 另类处理PUBREC
                //TODO 另类处理PUBCOMP
                break;
            default:
                break;
        }

    }
}
