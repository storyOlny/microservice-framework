package com.jyz.context;

import java.util.Map;
import java.util.Set;

public class BootSupportContext {

    static BootSupportContextAdapter bootSupportContextAdapter;

    static{
        if(bootSupportContextAdapter==null){
            bootSupportContextAdapter = new BootSupportBasicContextAdapter();
        }

    }

    public static BootSupportContextAdapter getAdapter(){
        return bootSupportContextAdapter;
    }

    public static void setAdapter(BootSupportContextAdapter adapter){
        bootSupportContextAdapter = adapter;
    }

    public static void put(String key, Object value){
        bootSupportContextAdapter.put(key, value);
    }

    public static Object get(String key){
        return bootSupportContextAdapter.get(key);
    }


    public static void pullAll(Map map){
        bootSupportContextAdapter.putAll(map);
    }

    public static Object getOrDefault(String key, Object defaultValue){
        return bootSupportContextAdapter.getOrDefault(key, defaultValue);
    }

    public static void remove(String key){
        bootSupportContextAdapter.remove(key);
    }

    public static void clear(){
        bootSupportContextAdapter.clear();
    }

    public static Set<String> getKeys(){
        return bootSupportContextAdapter.getKeys();
    }

    public static Map getCopyofContextMap(){
        return bootSupportContextAdapter.getCopyofContextMap();
    }


    public static void setContextMap(Map contextMap){
        bootSupportContextAdapter.setContextMap(contextMap);
    }
}
