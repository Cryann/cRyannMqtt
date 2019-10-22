package com.cryann.mqttserver.config.listener;

import org.springframework.beans.factory.DisposableBean;

/**
 * @author: cRyann
 * @date: 2019/10/18 17:52
 * @description: 关闭时动作
 **/
public class CloseApplicationListener implements DisposableBean {
    @Override
    public void destroy() throws Exception {

    }
}
