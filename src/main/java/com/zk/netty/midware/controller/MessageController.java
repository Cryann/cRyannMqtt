package com.zk.netty.midware.controller;

import com.zk.netty.midware.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * @author cRyann
 * @date 2018/12/11 0011 17:11
 * @description:
 */
public class MessageController {
    @Autowired
    MessageRepository messageRepository;

}
