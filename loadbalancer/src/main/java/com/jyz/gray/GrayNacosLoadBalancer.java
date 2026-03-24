package com.jyz.gray;

import com.alibaba.cloud.nacos.balancer.NacosBalancer;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.*;
import org.springframework.cloud.loadbalancer.core.NoopServiceInstanceListSupplier;
import org.springframework.cloud.loadbalancer.core.ReactorServiceInstanceLoadBalancer;
import org.springframework.cloud.loadbalancer.core.ServiceInstanceListSupplier;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GrayNacosLoadBalancer implements ReactorServiceInstanceLoadBalancer {

    // 服务列表供应商
    private  ObjectProvider<ServiceInstanceListSupplier> serviceInstanceListSupplierProvider;
    private  String serviceId;

    public GrayNacosLoadBalancer(ObjectProvider<ServiceInstanceListSupplier> serviceInstanceListSupplierProvider,
                                 String serviceId) {
        this.serviceInstanceListSupplierProvider = serviceInstanceListSupplierProvider;
        this.serviceId = serviceId;
    }
    @Override
    public Mono<Response<ServiceInstance>> choose(Request request) {
        ServiceInstanceListSupplier supplier = serviceInstanceListSupplierProvider.getIfAvailable(
                NoopServiceInstanceListSupplier::new);

        return supplier.get(request).next().map(serviceInstances -> getInstanceResponse(request,serviceInstances));
    }

    private Response<ServiceInstance> getInstanceResponse(Request request, List<ServiceInstance>serviceInstances) {

        if(serviceInstances.isEmpty()){
            return  new EmptyResponse();
        }
        DefaultRequestContext context = (DefaultRequestContext) request.getContext();
        RequestData requestData = (RequestData) context.getClientRequest();
        String grayFlagStr = requestData.getHeaders().getFirst("gray");
        boolean grayFlay = Boolean.parseBoolean(grayFlagStr);
        List<ServiceInstance> instanceList = serviceInstances;
        List<ServiceInstance> grayInstanceList = instanceList.stream().filter(serviceInstance -> {
            Map<String,String> metadata = serviceInstance.getMetadata();
            Boolean instanceIsGray = Boolean.valueOf(metadata.getOrDefault("gray",Boolean.FALSE.toString()));
            return grayFlay==instanceIsGray;
        }).collect(Collectors.toList());

        if(!grayInstanceList.isEmpty()){
            instanceList = grayInstanceList;
        }
        ServiceInstance instance = NacosBalancer.getHostByRandomWeight3(instanceList);
        return new DefaultResponse(instance);
    }
}
