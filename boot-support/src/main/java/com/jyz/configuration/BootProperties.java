package com.jyz.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "jyz")
public class BootProperties {

    private final ShutDownProperties shutDown = new ShutDownProperties();

    public ShutDownProperties getShutDown() {
        return shutDown;
    }

    public static class ShutDownProperties {

        private boolean enable = true;

        private int maxTimeoutwaitSeconds = 60;

        private int registerTimeoutwaitSeconds = 30;

        public boolean isEnable() {
            return enable;
        }
        public void setEnable(boolean enable) {
            this.enable = enable;
        }

        public int getMaxTimeoutwaitSeconds() {
            return maxTimeoutwaitSeconds;
        }

        public void setMaxTimeoutwaitSeconds(int maxTimeoutwaitSeconds) {
            this.maxTimeoutwaitSeconds = maxTimeoutwaitSeconds;
        }

        public int getRegisterTimeoutwaitSeconds(){
            return registerTimeoutwaitSeconds;
        }

        public void setRegisterTimeoutwaitSeconds(int registerTimeoutwaitSeconds){
            this.registerTimeoutwaitSeconds = registerTimeoutwaitSeconds;
        }
    }
}
