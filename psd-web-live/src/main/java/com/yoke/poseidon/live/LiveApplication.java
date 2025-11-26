package com.yoke.poseidon.live;

import org.modelmapper.ModelMapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * @Author Yoke
 * @Date 2025/11/26 下午4:00
 */
@MapperScan(basePackages = "com.yoke.poseidon.live.mapper")
@SpringBootApplication
public class LiveApplication {

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

    public static void main(String[] args) {
        SpringApplication.run(LiveApplication.class, args);
    }

}
