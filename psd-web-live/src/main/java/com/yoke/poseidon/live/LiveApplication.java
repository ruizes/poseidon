package com.yoke.poseidon.live;

import org.modelmapper.ModelMapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

/**
 * 直播服务启动类
 * @Author Yoke
 * @Date 2024/05/20 下午1:44
 */
@MapperScan(basePackages = "com.yoke.poseidon.live.mapper")
@SpringBootApplication
@EnableFeignClients
public class LiveApplication {

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

    public static void main(String[] args) {
        SpringApplication.run(LiveApplication.class, args);
    }
}
