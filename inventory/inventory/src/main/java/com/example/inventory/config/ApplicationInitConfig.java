package com.example.inventory.config;

import com.example.inventory.initializer.CategoryInitializer;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ApplicationInitConfig {
    CategoryInitializer categoryInitializer;

    @Bean
    ApplicationRunner applicationRunner() {
        return args -> {
            categoryInitializer.initializeCategory();
        };
    }
}
