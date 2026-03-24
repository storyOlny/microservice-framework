package com.jyz.shutdown;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;

import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;

public interface Shutdown {

    default void shutdown(ShutdownWrapper wrapper, ApplicationContext applicationContext,long delay) {

        new Timer().schedule(new TimerTask() {
            @Override
            public void run() {
                Runtime.getRuntime().halt(1);
            }
        }, TimeUnit.SECONDS.toMillis(delay));
        try{
            wrapper.preShutdown();

            doshutdown(delay-1);

            SpringApplication.exit(applicationContext);
        }catch (Exception e){
            System.exit(1);
        }


    }

    void doshutdown(long delay) throws InterruptedException;
}
