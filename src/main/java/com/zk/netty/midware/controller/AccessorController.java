package com.zk.netty.midware.controller;

import com.zk.netty.midware.modle.Accessor;
import com.zk.netty.midware.modle.ChannelPool;
import com.zk.netty.midware.modle.Topic;
import com.zk.netty.midware.repository.AccessorRepository;
import com.zk.netty.midware.repository.TopicRepository;
import io.netty.channel.ChannelHandlerContext;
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
public class AccessorController implements RegisteredClient<ChannelHandlerContext>, SubscribeTopics {
    @Autowired
    AccessorRepository accessorRepository;
    @Autowired
    TopicRepository topicRepository;

    @Override
    public String registered(ChannelHandlerContext context) {
        //TODO add H2 DB
        //TODO add Pool
        String id = context.channel().id().asLongText();
        Accessor accessor = accessorRepository.findByChannelId(id);
        if (accessor == null) {
            accessor = new Accessor();
            accessor.setChannelId(id);
            accessor.setActiveTime(System.currentTimeMillis());
            accessorRepository.save(accessor);
            ChannelPool.instance().addContext(context);
        }
        return id;
    }

    @Override
    public String unRegistered(ChannelHandlerContext context) {
        String id = context.channel().id().asLongText();
        Accessor accessor = accessorRepository.findByChannelId(id);
        if (accessor != null) {
            accessorRepository.delete(accessor);
            ChannelPool.instance().delContext(context);
        }
        return id;
    }

    @Override
    public boolean subscribe(Accessor accessor, String... urls) {
        Set set = new HashSet<>();

        List<String> list = Arrays.asList(urls);
        for (String url : list) {
            Topic topic = topicRepository.findByUrlContains(url);
            if (topic == null) {
                topic = new Topic();
                topic.setUrl(url);
                topic.setAccessor(accessor);
                set.add(topic);
            }
        }
        topicRepository.saveAll(set);
        return false;
    }
}
