package com.formal;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.formal.mapper") // 必须加，扫描 Mapper 接口
public class FormalApplication {
	public static void main(String[] args) {
		SpringApplication.run(FormalApplication.class, args);
	}
}