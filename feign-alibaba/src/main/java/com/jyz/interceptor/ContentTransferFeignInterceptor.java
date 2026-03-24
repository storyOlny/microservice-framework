package com.jyz.interceptor;

import com.jyz.context.BootSupportContext;
import com.jyz.context.HeaderTransferProperties;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Map;

import static com.jyz.constant.LoadbalancerConstant.GRAY;

public class ContentTransferFeignInterceptor implements RequestInterceptor {

    @Autowired
    private HeaderTransferProperties  headerTransferProperties;
    @Override
    public void apply(RequestTemplate requestTemplate) {
        Map contextMap = BootSupportContext.getCopyofContextMap();
        if(contextMap != null && !contextMap.isEmpty()){
            contextMap.forEach((ke,v)->{
                if(headerTransferProperties.getHeaders().contains(ke.toString().toLowerCase())){
                    requestTemplate.header((String) ke,(String) v);
                }
            });
        }
        requestTemplate.header(GRAY,String.valueOf(Boolean.TRUE.toString().equals(contextMap.get(GRAY))));
    }
}
