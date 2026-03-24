package com.jyz.configuration;

import com.jyz.context.HeaderTransferProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties({HeaderTransferProperties.class, BootProperties.class})
public class BootAutoConfiguration {
}
