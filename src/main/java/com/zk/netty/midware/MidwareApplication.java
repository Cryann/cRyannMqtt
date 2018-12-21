package com.zk.netty.midware;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MidwareApplication {

    public static void main(String[] args) {
//        try {
//            Server.createTcpServer().start();
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
        SpringApplication.run(MidwareApplication.class, args);
    }
}
