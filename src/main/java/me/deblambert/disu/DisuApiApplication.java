package me.deblambert.disu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class DisuApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(DisuApiApplication.class, args);
    }

}
