package com.example.wallpaper;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class WallpaperApplication {
    public static void main(String[] args) {
        SpringApplication.run(WallpaperApplication.class, args);
    }
}
