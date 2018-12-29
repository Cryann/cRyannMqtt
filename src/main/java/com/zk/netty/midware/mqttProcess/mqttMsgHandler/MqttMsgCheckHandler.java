package com.zk.netty.midware.mqttProcess.mqttMsgHandler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * @author cRyann
 * @date 2018/12/28 0028 15:28
 * @description:
 */
@Component
@Order(1)
public class MqttMsgCheckHandler implements CommandLineRunner {

    private static MqttHandler handler;

    private static List<MqttHandler> list = new ArrayList<>();

    @Autowired
    Map<String, MqttHandler> mqttHandlerMap;

    @Override
    public void run(String... args) {
        list = new ArrayList(mqttHandlerMap.values());
        handler = list.get(0);
        Stream.iterate(1, i -> i + 1).limit(list.size() - 1).forEach(i -> {
            handler.setPrevious(list.get(i - 1));
            handler.setNext(list.get(i));
        });
    }

    public static MqttHandler mqttHandler() {
        return list.stream().findFirst().orElseGet(null);
    }

    public static void delHandler(MqttHandler handler) {

    }

    /**
     *
     **/
    public static void addHandler(MqttHandler mqttHandler, boolean flag) {
        if (flag) {
            list.get(0).setPrevious(mqttHandler);
            mqttHandler.setNext(list.get(0));
        } else {
            mqttHandler.setPrevious(list.get(list.size()));
            list.get(list.size()).setNext(mqttHandler);
        }
    }
}
