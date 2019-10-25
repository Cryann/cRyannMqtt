package com.cryann.mqttserver.enums;/**

/**
 * 确认状态
 *
 * @author cRyann
 * @create 2018-01-06 17:15
 **/
public enum ConfirmStatus {
    /**
     * 消息接受
     */
    PUB,
    /**
    *  消息接受后应答
    **/
    PUBREC,
    /**
    * 应答消息推动
    **/
    PUBREL,
    /**
    * 完成状态
    **/
    COMPLETE,
}
