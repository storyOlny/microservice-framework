package com.jyz.client;

import com.jyz.extension.RandomLoadBalancerConfig;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.boot.context.properties.bind.BindResult;
import org.springframework.boot.context.properties.bind.Binder;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClientSpecification;
import org.springframework.context.EnvironmentAware;
import org.springframework.core.env.Environment;
import org.springframework.util.StringUtils;

import java.util.List;

public class LoadBalancerClientConfigurationRegistrar implements BeanDefinitionRegistryPostProcessor, EnvironmentAware {

    private ClientsProperties clientProperties;

    /**
     * 在bean 定义注册表后处理阶段，注册客户单的负载均衡配置
     *
     * @param registry bean 定义注册表
     * @throws BeansException
     */
    @Override
    public void postProcessBeanDefinitionRegistry(BeanDefinitionRegistry registry) throws BeansException {

        String className = clientProperties.getDefaultClassName();
        List<ClientProperties> clients = clientProperties.getClients();
        if(StringUtils.hasText(className)){
            String defaultClassName = "default."+ className;
            registryClientConfiguration(registry,defaultClassName,new String[]{className});
        }
        if(clients!=null&&!clients.isEmpty()){
            for (ClientProperties client : clients) {
                String providerApplicationName = client.getProviderApplicationName();
                registryClientConfiguration(registry,providerApplicationName+"."+client.getProviderApplicationName(),
                        new String[]{client.getClassName()});
            }
        }

    }

    @Override
    public void setEnvironment(Environment environment) {
        BindResult<ClientsProperties> bindResult = Binder.get( environment).bind(ClientsProperties.PREFIX,
                ClientsProperties.class);
        if(bindResult.isBound()){
            clientProperties = bindResult.get();
        }else{
            clientProperties = new ClientsProperties();
            clientProperties.setDefaultClassName(RandomLoadBalancerConfig.class.getName());
        }
    }

    private void registryClientConfiguration(BeanDefinitionRegistry registry,Object name,Object configuration){
        BeanDefinitionBuilder builder = BeanDefinitionBuilder.genericBeanDefinition(LoadBalancerClientSpecification.class);
        builder.addConstructorArgValue(name);
        builder.addConstructorArgValue(configuration);
        registry.registerBeanDefinition(name+".LoadBalancerClientSpecification",builder.getBeanDefinition());
    }

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory configurableListableBeanFactory)
            throws BeansException {

    }
}
