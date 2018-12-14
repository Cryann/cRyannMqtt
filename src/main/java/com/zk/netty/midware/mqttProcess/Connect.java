package com.zk.netty.midware.mqttProcess;

import io.netty.channel.Channel;
import io.netty.handler.codec.mqtt.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * @author cRyann
 * @date 2018/12/14 0014 11:31
 * @description:
 */
@Component("processConnect")
@Slf4j
public class Connect implements BasicProcess<MqttConnectMessage>{

    @Override
    public void process(Channel ctx,MqttConnectMessage message) {
        log.info("Process Action : [{}]",this.getClass().getSimpleName());
        //首先查看保留位是否为0，不为0则断开连接,协议P24
        // netty 默认类不判断保留位(byte0 后4位)
        //处理protocol name和protocol version, 如果返回码!=0，sessionPresent必为0，协议P24,P32
        if (!("MQTT").equals(message.variableHeader().name()) ||
                message.variableHeader().version() != 4 ) {

            MqttConnAckMessage mqttConnAckMessage = new MqttConnAckMessage(new MqttFixedHeader(MqttMessageType.CONNACK, false, MqttQoS.AT_LEAST_ONCE, false,0)
            ,new MqttConnAckVariableHeader(MqttConnectReturnCode.CONNECTION_REFUSED_UNACCEPTABLE_PROTOCOL_VERSION,false));

            ctx.writeAndFlush(mqttConnAckMessage);
            ctx.close();//版本或协议名不匹配，则断开该客户端连接
            return;
        }
        MqttConnAckMessage mqttConnAckMessage = new MqttConnAckMessage(new MqttFixedHeader(MqttMessageType.CONNACK, false, MqttQoS.AT_LEAST_ONCE, false,0)
                ,new MqttConnAckVariableHeader(MqttConnectReturnCode.CONNECTION_ACCEPTED,false));
        ctx.writeAndFlush(mqttConnAckMessage);
//        //处理clientID为null或长度为0的情况，协议P29
//        if (connectMessage.getPayload().getClientId() == null || connectMessage.getPayload().getClientId().length() == 0) {
//            //clientID为null的时候，cleanSession只能为1,此时给client设置一个随机的，不存在的mac地址为ID，否则，断开连接
//            if (connectMessage.getVariableHeader().isCleanSession()) {
//                boolean isExist = true;
//                String macClientID = StringTool.generalMacString();
//                while (isExist) {
//                    ConnectionDescriptor connectionDescriptor = clients.get(macClientID);
//                    if (connectionDescriptor == null) {
//                        connectMessage.getPayload().setClientId(macClientID);
//                        isExist = false;
//                    } else {
//                        macClientID = StringTool.generalMacString();
//                    }
//                }
//            } else {
//                log.info("客户端ID为空，cleanSession为0，根据协议，不接收此客户端");
//                ConnAckMessage connAckMessage = (ConnAckMessage) MQTTMesageFactory.newMessage(
//                        FixedHeader.getConnAckFixedHeader(),
//                        new ConnAckVariableHeader(ConnectionStatus.IDENTIFIER_REJECTED, false),
//                        null);
//                client.writeAndFlush(connAckMessage);
//                client.close();
//                return;
//            }
//        }
//
////		//检查clientID的格式符合与否
////		if (!StringTool.isMacString(connectMessage.getPayload().getClientId())) {
////			Log.info("客户端ID为{"+connectMessage.getPayload().getClientId()+"}，拒绝此客户端");
////			ConnAckMessage connAckMessage = (ConnAckMessage) MQTTMesageFactory.newMessage(
////					FixedHeader.getConnAckFixedHeader(),
////					new ConnAckVariableHeader(ConnectionStatus.IDENTIFIER_REJECTED, false),
////					null);
////			client.writeAndFlush(connAckMessage);
////			client.close();
////			return;
////		}
//
//        //如果会话中已经存储了这个新连接的ID，就关闭之前的clientID
//        if (clients.containsKey(connectMessage.getPayload().getClientId())) {
//            Log.error("客户端ID{"+connectMessage.getPayload().getClientId()+"}已存在，强制关闭老连接");
//            Channel oldChannel = clients.get(connectMessage.getPayload().getClientId()).getClient();
//            boolean cleanSession = NettyAttrManager.getAttrCleanSession(oldChannel);
//            if (cleanSession) {
//                cleanSession(connectMessage.getPayload().getClientId());
//            }
//            oldChannel.close();
//        }
//
//        //若至此没问题，则将新客户端连接加入client的维护列表中
//        ConnectionDescriptor connectionDescriptor =
//                new ConnectionDescriptor(connectMessage.getPayload().getClientId(),
//                        client, connectMessage.getVariableHeader().isCleanSession());
//        this.clients.put(connectMessage.getPayload().getClientId(), connectionDescriptor);
//        //处理心跳包时间，把心跳包时长和一些其他属性都添加到会话中，方便以后使用
//        int keepAlive = connectMessage.getVariableHeader().getKeepAlive();
//        Log.debug("连接的心跳包时长是 {" + keepAlive + "} s");
//        NettyAttrManager.setAttrClientId(client, connectMessage.getPayload().getClientId());
//        NettyAttrManager.setAttrCleanSession(client, connectMessage.getVariableHeader().isCleanSession());
//        //协议P29规定，在超过1.5个keepAlive的时间以上没收到心跳包PingReq，就断开连接(但这里要注意把单位是s转为ms)
//        NettyAttrManager.setAttrKeepAlive(client, keepAlive);
//        //添加心跳机制处理的Handler
//        client.pipeline().addFirst("idleStateHandler", new IdleStateHandler(keepAlive, Integer.MAX_VALUE, Integer.MAX_VALUE, TimeUnit.SECONDS));
//
//        //处理Will flag（遗嘱信息）,协议P26
//        if (connectMessage.getVariableHeader().isHasWill()) {
//            QoS willQos = connectMessage.getVariableHeader().getWillQoS();
//            ByteBuf willPayload = Unpooled.buffer().writeBytes(connectMessage.getPayload().getWillMessage().getBytes());//获取遗嘱信息的具体内容
//            WillMessage will = new WillMessage(connectMessage.getPayload().getWillTopic(),
//                    willPayload, connectMessage.getVariableHeader().isWillRetain(),willQos);
//            //把遗嘱信息与和其对应的的clientID存储在一起
//            willStore.put(connectMessage.getPayload().getClientId(), will);
//        }
//
//        //处理身份验证（userNameFlag和passwordFlag）
//        if (connectMessage.getVariableHeader().isHasUsername() &&
//                connectMessage.getVariableHeader().isHasPassword()) {
//            String userName = connectMessage.getPayload().getUsername();
//            String pwd = connectMessage.getPayload().getPassword();
//            //此处对用户名和密码做验证
//            if (!authenticator.checkValid(userName, pwd)) {
//                ConnAckMessage connAckMessage = (ConnAckMessage) MQTTMesageFactory.newMessage(
//                        FixedHeader.getConnAckFixedHeader(),
//                        new ConnAckVariableHeader(ConnectionStatus.BAD_USERNAME_OR_PASSWORD, false),
//                        null);
//                client.writeAndFlush(connAckMessage);
//                return;
//            }
//        }
//
//        //处理cleanSession为1的情况
//        if (connectMessage.getVariableHeader().isCleanSession()) {
//            //移除所有之前的session并开启一个新的，并且原先保存的subscribe之类的都得从服务器删掉
//            cleanSession(connectMessage.getPayload().getClientId());
//        }

        //TODO 此处生成一个token(以后每次客户端每次请求服务器，都必须先验证此token正确与否)，并把token保存到本地以及传回给客户端
        //鉴权获取不应该在这里做

//        String token = StringTool.generalRandomString(32);
//        sessionStore.addSession(connectMessage.getClientId(), token);
//        //把荷载封装成json字符串
//        JSONObject jsonObject = new JSONObject();
//        try {
//			jsonObject.put("token", token);
//		} catch (JSONException e) {
//			e.printStackTrace();
//		}
//
//        //处理回写的CONNACK,并回写，协议P29
//        ConnAckMessage okResp = null;
//        //协议32,session present的处理
//        if (!connectMessage.getVariableHeader().isCleanSession() &&
//                sessionStore.searchSubscriptions(connectMessage.getPayload().getClientId())) {
//            okResp = (ConnAckMessage) MQTTMesageFactory.newMessage(
//                    FixedHeader.getConnAckFixedHeader(),
//                    new ConnAckVariableHeader(ConnectionStatus.ACCEPTED, true),
//                    null);
//        }else{
//            okResp = (ConnAckMessage) MQTTMesageFactory.newMessage(
//                    FixedHeader.getConnAckFixedHeader(),
//                    new ConnAckVariableHeader(ConnectionStatus.ACCEPTED, false),
//                    null);
//        }
//
//        client.writeAndFlush(okResp);
//        Log.info("CONNACK处理完毕并成功发送");
//        Log.info("连接的客户端clientID="+connectMessage.getPayload().getClientId()+", " +
//                "cleanSession为"+connectMessage.getVariableHeader().isCleanSession());
//
//        //如果cleanSession=0,需要在重连的时候重发同一clientID存储在服务端的离线信息
//        if (!connectMessage.getVariableHeader().isCleanSession()) {
//            //force the republish of stored QoS1 and QoS2
//            republishMessage(connectMessage.getPayload().getClientId());
//        }
    }
}
