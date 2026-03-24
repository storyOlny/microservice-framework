package com.jyz.shutdown;

import org.apache.catalina.connector.Connector;
import org.springframework.boot.web.embedded.tomcat.TomcatConnectorCustomizer;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class TomcatShutdown implements Shutdown, TomcatConnectorCustomizer {

    private volatile  Connector connector;
    @Override
    public void doshutdown(long delay) throws InterruptedException {
        final Executor executor = connector.getProtocolHandler().getExecutor();
        final ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executor;
        threadPoolExecutor.shutdown();
        if(threadPoolExecutor.awaitTermination(delay, TimeUnit.SECONDS)){

        }else {

        }

    }

    @Override
    public void customize(Connector connector) {
        this.connector = connector;
    }
}
