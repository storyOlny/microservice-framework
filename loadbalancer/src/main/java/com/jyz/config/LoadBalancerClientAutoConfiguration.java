package com.jyz.config;

import com.jyz.client.ClientsProperties;
import com.jyz.client.LoadBalancerClientConfigurationRegistrar;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(ClientsProperties.class)
@ConditionalOnProperty(name = "jyz.loadbalancer.register-config",havingValue = "true",matchIfMissing = true)
public class LoadBalancerClientAutoConfiguration {

    @Bean
    public LoadBalancerClientConfigurationRegistrar loadBalancerClientConfigurationRegistrar() {
        return new LoadBalancerClientConfigurationRegistrar();
    }
}
