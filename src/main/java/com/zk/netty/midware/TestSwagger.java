package com.zk.netty.midware;

import com.zk.netty.midware.modle.Message;
import com.zk.netty.midware.repository.AccessorRepository;
import com.zk.netty.midware.repository.MessageRepository;
import io.netty.handler.codec.mqtt.MqttQoS;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.regex.qual.Regex;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author cRyann
 * @date 2018/12/7 0007 10:06
 * @description:
 */
@RestController
@RequestMapping("/test")
@Api("localTest")
@Slf4j
public class TestSwagger {

    @Autowired
    MessageRepository messageRepository;
    @Autowired
    AccessorRepository accessorRepository;

    @ApiOperation(value = "install")
    @PostMapping(value = "install")
    public Object install(@RequestParam String msg) {

//        Matcher regex = r.matcher()
        return accessorRepository.findByTopicFilter("");
//        return "";
    }
}
