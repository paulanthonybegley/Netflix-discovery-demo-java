package com.netflix.discovery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.modulith.Modulithic;

@SpringBootApplication
@Modulithic
public class NetflixDiscoveryApplication {

    public static void main(String[] args) {
        SpringApplication.run(NetflixDiscoveryApplication.class, args);
    }
}