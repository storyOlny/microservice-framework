package com.jyz.configuration;

import com.alibaba.cloud.nacos.registry.NacosAutoServiceRegistration;
import com.jyz.shutdown.GracefulDownLifecycleProcessor;
import com.jyz.shutdown.Shutdown;
import com.jyz.shutdown.ShutdownWrapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Optional;

@Configuration
@EnableConfigurationProperties({BootProperties.class})
@ConditionalOnProperty(name = {"jyz.shutdown.enable","spring.cloud.nacos.discovery.enabled"},havingValue = "true",
        matchIfMissing =
        true)
public class NacosClientShutdownAutoConfiguration {

    @Bean
    public GracefulDownLifecycleProcessor gracefulDownLifecycleProcessor(BootProperties bootProperties,
                                                                         ApplicationContext applicationContext,
                                                                         Optional<ShutdownWrapper> shutdownWrapper,
                                                                         Shutdown shutdown){
        return new GracefulDownLifecycleProcessor(bootProperties.getShutDown(),applicationContext,
                shutdownWrapper.orElse(null),shutdown);

    }

    @Bean
    public ShutdownWrapper shutdownWrapper(ApplicationContext context,
                                           NacosAutoServiceRegistration nacosAutoServiceRegistration,
                                           BootProperties bootProperties){

        return ()->{
            nacosAutoServiceRegistration.stop();
            Thread.sleep(bootProperties.getShutDown().getRegisterTimeoutwaitSeconds()*1000);
            SpringApplication.exit(context);
            ((ConfigurableApplicationContext)context).close();
        };



    }


}
