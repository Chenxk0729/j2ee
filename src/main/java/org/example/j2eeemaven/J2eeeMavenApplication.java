package org.example.j2eeemaven;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("org.example.j2eeemaven.mapper") // 必须加
public class J2eeeMavenApplication {
    public static void main(String[] args) {
        SpringApplication.run(J2eeeMavenApplication.class, args);
    }
}