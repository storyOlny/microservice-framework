package com.jyz.client;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.List;

@Data
@ConfigurationProperties(prefix = ClientsProperties.PREFIX)
public class ClientsProperties {

    public static final String PREFIX = "jyz.loadbalancer";

    private String defaultClassName;

    private List<ClientProperties> clients = new ArrayList<>();

}
