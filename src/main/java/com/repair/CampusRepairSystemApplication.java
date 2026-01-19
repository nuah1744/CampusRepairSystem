package com.repair;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.repair.mapper")
public class CampusRepairSystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(CampusRepairSystemApplication.class, args);
    }
}