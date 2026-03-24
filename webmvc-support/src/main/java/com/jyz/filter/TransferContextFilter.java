package com.jyz.filter;



import com.jyz.context.BootSupportContext;
import com.jyz.context.HeaderTransferProperties;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.multipart.support.StandardMultipartHttpServletRequest;

import javax.servlet.*;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Map;

public class TransferContextFilter implements Filter {

    @Autowired
    private HeaderTransferProperties headerTransferProperties;

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain)
            throws IOException, ServletException {
        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        Map<String,Object> map = BootSupportContext.getCopyofContextMap();
        for(Enumeration e = httpServletRequest.getHeaderNames();e.hasMoreElements();){
            String headerName  = (String) e.nextElement();
            if(headerTransferProperties.getHeaders().contains(headerName.toLowerCase())){
                map.put(headerName,httpServletRequest.getHeader(headerName));
            }
        }

        BootSupportContext.setContextMap(map);
        initMdc(map);
        filterChain.doFilter(servletRequest,  servletResponse);
        clear();
    }

    private void initMdc(Map<String, Object> map){
        map.forEach((key,value)->{
            MDC.put(key.toString(),value.toString());
        });
    }

    private void clear(){
        MDC.clear();
        BootSupportContext.clear();
    }
}
