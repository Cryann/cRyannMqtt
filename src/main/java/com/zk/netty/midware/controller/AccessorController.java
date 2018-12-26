package com.zk.netty.midware.controller;

import com.zk.netty.midware.modle.Accessor;
import com.zk.netty.midware.modle.Topic;
import com.zk.netty.midware.repository.AccessorRepository;
import com.zk.netty.midware.repository.TopicRepository;
import io.netty.channel.Channel;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @author cRyann
 * @date 2018/12/11 0011 10:21
 * @description:
 */
@RestController("AccessorController")
@RequestMapping("/test")
@Api("localTest")
public class AccessorController implements RegisteredClient<Channel>, SubscribeTopics {
    @Autowired
    AccessorRepository accessorRepository;
    @Autowired
    TopicRepository topicRepository;

    @Override
    public String registered(Channel channel) {
        //TODO add H2 DB
        //TODO add Pool
        String id = channel.id().asShortText();
//        Accessor accessor = accessorRepository.findByChannelId(id);
//        if (accessor == null) {
//            accessor = new Accessor();
//            accessor.setChannelId(id);
//            accessor.setActiveTime(System.currentTimeMillis());
//            accessorRepository.save(accessor);
//            ChannelPool.instance().addContext(channel);
//        }
        return id;
    }

    @Override
    public String unRegistered(Channel channel) {
        String id = channel.id().asShortText();
//        Accessor accessor = accessorRepository.findByChannelId(id);
//        if (accessor != null) {
//            accessorRepository.delete(accessor);
//            ChannelPool.instance().delContext(channel);
//        }
        return id;
    }

    @Override
    public boolean subscribe(Accessor accessor, String... urls) {
        Set set = new HashSet<>();

        List<String> list = Arrays.asList(urls);
//        for (String url : list) {
//            Topic topic = topicRepository.findByTopicFilter(url).get();
//            if (topic == null) {
//                topic = new Topic();
//                set.add(topic);
//            }
//        }
//        topicRepository.saveAll(set);
        return false;
    }
}
