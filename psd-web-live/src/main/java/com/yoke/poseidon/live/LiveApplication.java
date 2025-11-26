package com.yoke.poseidon.live;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * 直播服务启动类
 *
 * @author yoke
 * @since 2024-05-20
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableTransactionManagement
public class LiveApplication {

    public static void main(String[] args) {
        SpringApplication.run(LiveApplication.class, args);
    }

}
