package com.jyz.context;

import org.springframework.boot.context.properties.ConfigurationProperties;

import javax.annotation.PostConstruct;
import java.util.List;

@ConfigurationProperties(prefix = "jyz.header.transfer")
public class HeaderTransferProperties {

    private List<String> headers;

    private final String[] DEFAULT_HEADERS = new String[]{"gray"};

    @PostConstruct
    private void init() {
        for (String defaultHeader:DEFAULT_HEADERS) {
            if(!headers.contains(defaultHeader.toLowerCase())){
                this.headers.add(defaultHeader.toLowerCase());
            }
        }
    }

    public List<String> getHeaders() {
        return headers;
    }

    public void setHeaders(List<String> headersnew) {
        for (String header:headersnew) {
            if(!headers.contains(header)){
                this.headers.add(header);
            }
        }
    }
}
