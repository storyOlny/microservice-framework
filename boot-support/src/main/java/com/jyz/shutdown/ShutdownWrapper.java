package com.jyz.shutdown;

public interface ShutdownWrapper {

    void preShutdown() throws InterruptedException;
}
