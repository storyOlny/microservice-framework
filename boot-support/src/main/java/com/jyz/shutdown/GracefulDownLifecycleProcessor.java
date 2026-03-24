package com.jyz.shutdown;

import com.jyz.configuration.BootProperties;
import com.jyz.configuration.BootProperties.ShutDownProperties;
import com.jyz.context.BootSupportBasicContextAdapter;
import com.jyz.context.BootSupportContext;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.DefaultLifecycleProcessor;

public class GracefulDownLifecycleProcessor extends DefaultLifecycleProcessor {


    private ShutdownWrapper  shutdownWrapper;

    private ShutDownProperties shutDownProperties;
    private ApplicationContext applicationContext;
    private Shutdown shutdown;

    public GracefulDownLifecycleProcessor(ShutDownProperties shutDownProperties,ApplicationContext applicationContext
            ,ShutdownWrapper shutdownWrapper,Shutdown  shutdown
                                          )
    {
        this.shutdownWrapper = shutdownWrapper;
        this.shutDownProperties = shutDownProperties;
        this.shutdown = shutdown;
        this.applicationContext = applicationContext;
    }
    @Override
    public void onClose(){
        shutdown.shutdown(shutdownWrapper,applicationContext,shutDownProperties.getMaxTimeoutwaitSeconds());
        super.onClose();
    }
}
