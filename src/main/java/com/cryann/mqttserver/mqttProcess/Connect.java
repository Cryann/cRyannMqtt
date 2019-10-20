package com.cryann.mqttserver.mqttProcess;

import com.cryann.mqttserver.service.MqttAccessor;
import io.netty.channel.Channel;
import io.netty.handler.codec.mqtt.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author cRyann
 * @date 2018/12/14 0014 11:31
 * @description:
 */
@Component
@Slf4j
@ProcessType(MqttMessageType.CONNECT)
public class Connect implements BasicProcess<MqttConnectMessage> {

    @Autowired
    MqttAccessor mqttAccessor;

    @Override
    public void process(Channel ctx, MqttConnectMessage message) {
        MqttConnectVariableHeader header = message.variableHeader();
        MqttConnectPayload payload = message.payload();
        //协议检查
        //协议名非法
//        if (!"MQTT".equals(message.variableHeader().name())) {
//            log.warn("Channel from :[{}] 协议名非法", ctx.remoteAddress());
//            ctx.closeFuture();
//            return;
//        }
        //3.1.2.2 协议级别
        if ( 4 != header.version() ) {
            log.warn("Channel from :[{}] 协议级别非法", ctx.remoteAddress());
            MqttConnAckMessage msg = (MqttConnAckMessage) MqttMessageFactory.newMessage(
                    new MqttFixedHeader(MqttMessageType.CONNACK, false, MqttQoS.AT_MOST_ONCE, false, 2),
                    new MqttConnAckVariableHeader(MqttConnectReturnCode.CONNECTION_REFUSED_UNACCEPTABLE_PROTOCOL_VERSION, false),
                    null
            );
            ctx.writeAndFlush(msg);
            ctx.closeFuture();
            return;
        }

        // netty 默认类不判断保留位(byte0 后4位)
        //处理protocol name和protocol version, 如果返回码!=0，sessionPresent必为0，协议P24,P32
        if ( !("MQTT").equals(header.name()) ||
                header.version() != 4 ) {

            MqttConnAckMessage mqttConnAckMessage = new MqttConnAckMessage(new MqttFixedHeader(MqttMessageType.CONNACK, false, MqttQoS.AT_LEAST_ONCE, false, 0)
                    , new MqttConnAckVariableHeader(MqttConnectReturnCode.CONNECTION_REFUSED_UNACCEPTABLE_PROTOCOL_VERSION, false));

            ctx.writeAndFlush(mqttConnAckMessage);
            ctx.close();//版本或协议名不匹配，则断开该客户端连接
            return;
        }
        MqttConnAckMessage mqttConnAckMessage = new MqttConnAckMessage(new MqttFixedHeader(MqttMessageType.CONNACK, false, MqttQoS.AT_LEAST_ONCE, false, 0)
                , new MqttConnAckVariableHeader(MqttConnectReturnCode.CONNECTION_ACCEPTED, false));
        //TODO 需要增加配置文件读取
        if ( !"cryann".equals(payload.userName())
                || !"cryann".equals(new String(payload.passwordInBytes())) ) {
            log.debug("用户名或密码不正确");
            return;
        } else {
            log.info("用户:[{}] 连接成功 ", payload.userName());
        }
        // 增加连接用户 并 将成功登录的连接保存到channel连接池
        if ( mqttAccessor.addAccessor(ctx, message) ) {
            ctx.writeAndFlush(mqttConnAckMessage);
        }
    }
}
