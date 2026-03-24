package com.jyz.context;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class BootSupportBasicContextAdapter implements BootSupportContextAdapter{

    private InheritableThreadLocal<Map<String, Object>> contextMap = new InheritableThreadLocal<>();

    @Override
    public void put(String key, Object value) {
        Map<String,Object> map = contextMap.get();
        if(map == null){
            map = new HashMap();
            contextMap.set(map);
        }
        map.put(key, value);
    }

    @Override
    public Object get(String key) {
        Map<String,Object> map = contextMap.get();
        if(map != null){
            return map.get(key);
        }
        return null;
    }

    @Override
    public void remove(String key) {
        Map<String,Object> map = contextMap.get();
        if(map != null){
            map.remove(key);
        }
    }

    @Override
    public void clear() {
        Map<String,Object> map = contextMap.get();
        if(map != null){
            map.clear();
            contextMap.remove();
        }
    }

    @Override
    public Object getOrDefault(String key, Object defaultValue) {
        Object o = this.get(key);
        return o != null ? o : defaultValue;
    }

    @Override
    public void putAll(Map keyValue) {
        Map<String,Object> map = contextMap.get();

        if(map==null){
            map = new HashMap<>();
            contextMap.set(map);
        }
        map.putAll(keyValue);
    }

    @Override
    public Set<String> getKeys() {
        Map<String,Object> map = contextMap.get();
        if(map != null){
            return map.keySet();
        }
        return null;
    }

    @Override
    public Map getCopyofContextMap() {
        Map<String,Object> map = contextMap.get();
        if(map != null){
            return  new HashMap<>(map);
        }
        return new HashMap();
    }

    @Override
    public void setContextMap(Map contextMaNew) {
        contextMap.set(new HashMap(contextMaNew));
    }
}
