package org.example.ss12_01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@Slf4j // Sử dụng annotation của Lombok để ghi log chuyên nghiệp
public class Ss1201Application {

    public static void main(String[] args) {
        // Lệnh khởi chạy ứng dụng Spring Boot
        SpringApplication.run(Ss1201Application.class, args);

        // In ra dòng log đúng theo yêu cầu của bài tập
        System.out.println("\n***************************************************");
        System.out.println("Hospital Web Service is ready on Embedded Tomcat!");
        System.out.println("***************************************************\n");
    }

}