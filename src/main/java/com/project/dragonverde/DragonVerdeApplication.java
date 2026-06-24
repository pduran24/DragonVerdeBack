package com.project.dragonverde;

import com.project.dragonverde.config.AnalisisConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(AnalisisConfig.class)
public class DragonVerdeApplication {

    public static void main(String[] args) {
        SpringApplication.run(DragonVerdeApplication.class, args);
    }

}
