package com.zk.netty.midware.service.Impl;

import com.zk.netty.midware.enums.ConfirmStatus;
import com.zk.netty.midware.modle.MqttMessageStore;
import com.zk.netty.midware.modle.MqttSendMessage;
import com.zk.netty.midware.service.MsgStoreService;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.PooledByteBufAllocator;
import io.netty.buffer.PooledByteBufAllocatorMetric;
import io.netty.channel.Channel;
import io.netty.handler.codec.mqtt.MqttPublishMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Queue;

/**
 * @author cRyann
 * @date 2018/12/21 0021 16:40
 * @description:
 */
@Service("msgStoreService")
@Slf4j
public class MsgStoreServiceImpl implements MsgStoreService {
    @Override
    public boolean storeMsg(Channel channel, MqttPublishMessage message) {
        try {

            MqttSendMessage sendMqttMessage = new MqttSendMessage();
//            sendMqttMessage.setCrcLen(0);
//            sendMqttMessage.setCrc(new byte[]());
            sendMqttMessage.setMessageId(message.variableHeader().packetId());
            sendMqttMessage.setChannel(channel);
            sendMqttMessage.setConfirmStatus(ConfirmStatus.PUB);
            sendMqttMessage.setTime(System.currentTimeMillis());

            ByteBuf byteBuf = message.payload();
            byte[] byteArray = new byte[byteBuf.capacity()];
            byteBuf.readBytes(byteArray);

            sendMqttMessage.setByteBuf(byteArray);
            sendMqttMessage.setRetain(message.fixedHeader().isRetain());
            sendMqttMessage.setQos(message.fixedHeader().qosLevel());
            sendMqttMessage.setTopic(message.variableHeader().topicName());
            sendMqttMessage.setDup(false);
            sendMqttMessage.setMessageType(message.fixedHeader().messageType());
            sendMqttMessage.setRemainingLength(0);

            MqttMessageStore.instance().addMsg(channel, sendMqttMessage);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 返回队列头部的元素             如果队列为空，则返回null
     **/
    @Override
    public MqttSendMessage peekMsg(Channel channe) {
        try {
            String key = channe.id().asShortText();
            Queue<MqttSendMessage> queue = MqttMessageStore.instance().getMq(key);
            log.info("[{}] Size[{}]", key);
            return queue.peek();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 移除并返问队列头部的元素    如果队列为空，则返回null
     **/
    @Override
    public MqttSendMessage pollMsg(Channel channe) {
        try {
            String key = channe.id().asShortText();
            Queue<MqttSendMessage> queue = MqttMessageStore.instance().getMq(key);
            log.info("[{}]", key);
            return queue.poll();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
