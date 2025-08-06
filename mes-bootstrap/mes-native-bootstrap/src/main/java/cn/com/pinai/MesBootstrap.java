package cn.com.pinai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MesBootstrap {

    public static void main(String[] args) {
        SpringApplication.run(MesBootstrap.class, args);
    }

}
