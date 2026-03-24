package com.jyz.extension;

import com.jyz.gray.GrayNacosLoadBalancer;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.loadbalancer.core.ReactorLoadBalancer;
import org.springframework.cloud.loadbalancer.core.ServiceInstanceListSupplier;
import org.springframework.cloud.loadbalancer.support.LoadBalancerClientFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

public class GrayLoadBalancerConfig {

    @Bean
    ReactorLoadBalancer<ServiceInstance> grayNacosLoadbalancer(Environment environment, LoadBalancerClientFactory loadBalancerClientFactory){

        String name = environment.getProperty(LoadBalancerClientFactory.PROPERTY_NAME);
        return new GrayNacosLoadBalancer(loadBalancerClientFactory.getLazyProvider(name,
                ServiceInstanceListSupplier.class),name);
    }
}
