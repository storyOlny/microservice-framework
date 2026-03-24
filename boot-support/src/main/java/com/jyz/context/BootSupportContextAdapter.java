package com.jyz.context;

import java.util.Map;
import java.util.Set;

public interface BootSupportContextAdapter {

    void put(String key, Object value);

    Object get(String key);

    void remove(String key);

    void clear();

    Object getOrDefault(String key, Object defaultValue);

    void putAll(Map keyValue);

    Set<String> getKeys();

    Map getCopyofContextMap();

    void setContextMap(Map contextMap);
}
