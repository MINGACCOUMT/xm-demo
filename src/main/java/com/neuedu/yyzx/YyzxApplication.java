package com.neuedu.yyzx;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 东软颐养中心 - Spring Boot + Thymeleaf 启动入口
 *
 * @author neuedu
 */
@SpringBootApplication
@MapperScan(basePackages = "com.neuedu.yyzx.mapper")
public class YyzxApplication {

    public static void main(String[] args) {
        SpringApplication.run(YyzxApplication.class, args);
    }

}
