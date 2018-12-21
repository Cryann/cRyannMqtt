package com.zk.netty.midware.mqttProcess;

import com.zk.netty.midware.service.MqttAccessor;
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
@Component("processConnect")
@Slf4j
public class Connect implements BasicProcess<MqttConnectMessage> {

    @Autowired
    MqttAccessor mqttAccessor;

    @Override
    public void process(Channel ctx, MqttConnectMessage message) {
        log.info("Process Action : [{}]", this.getClass().getSimpleName());
        //首先查看保留位是否为0，不为0则断开连接,协议P24
        // netty 默认类不判断保留位(byte0 后4位)
        //处理protocol name和protocol version, 如果返回码!=0，sessionPresent必为0，协议P24,P32
        if (!("MQTT").equals(message.variableHeader().name()) ||
                message.variableHeader().version() != 4) {

            MqttConnAckMessage mqttConnAckMessage = new MqttConnAckMessage(new MqttFixedHeader(MqttMessageType.CONNACK, false, MqttQoS.AT_LEAST_ONCE, false, 0)
                    , new MqttConnAckVariableHeader(MqttConnectReturnCode.CONNECTION_REFUSED_UNACCEPTABLE_PROTOCOL_VERSION, false));

            ctx.writeAndFlush(mqttConnAckMessage);
            ctx.close();//版本或协议名不匹配，则断开该客户端连接
            return;
        }
        MqttConnAckMessage mqttConnAckMessage = new MqttConnAckMessage(new MqttFixedHeader(MqttMessageType.CONNACK, false, MqttQoS.AT_LEAST_ONCE, false, 0)
                , new MqttConnAckVariableHeader(MqttConnectReturnCode.CONNECTION_ACCEPTED, false));
        //TODO 增加权限控制的判断
        //TODO 增加连接用户 并 将成功登录的连接保存到channel连接池
        if(mqttAccessor.addAccessor(ctx,message)){
            ctx.writeAndFlush(mqttConnAckMessage);
        }
    }
}
