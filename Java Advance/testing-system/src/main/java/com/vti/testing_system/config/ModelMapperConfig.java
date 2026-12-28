package com.vti.testing_system.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {//bean

    @Bean// tạo ra (bean)Object ModelMapper để dùng
    public ModelMapper initModelMapper() {
        return new ModelMapper();
    }
}
