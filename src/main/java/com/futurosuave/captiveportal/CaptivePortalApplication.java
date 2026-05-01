package com.futurosuave.captiveportal;

import com.futurosuave.captiveportal.config.UnifiProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(UnifiProperties.class)
public class CaptivePortalApplication {

    static void main(String[] args) {
        SpringApplication.run(CaptivePortalApplication.class, args);
    }

}
