package com.zk.netty.midware.controller;

/**
 * @author cRyann
 * @date 2018/12/11 0011 10:26
 * @description:
 */
public interface RegisteredClient<T> {
    String registered(T t);

    String unRegistered(T t);
}
