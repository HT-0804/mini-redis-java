package com.miniredis.cache;

import com.miniredis.storage.KeyValueStore;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class LRUCache implements KeyValueStore {
    private final int capacity ;
    private final Map<String,String> cache;

    public LRUCache(int capacity) {
        if(capacity <= 0){
            throw new IllegalArgumentException("Cache capacity must be greater than 0");
        }
        this.capacity = capacity;
        int initialCapacity = (int) Math.ceil(this.capacity / 0.75f)+1;
        this.cache = new LinkedHashMap<>(initialCapacity, 0.75f, true){
            @Override
            protected boolean removeEldestEntry(Map.Entry eldest) {
                return size() > capacity;
            }
        };
    }

    @Override
    public void set(String key, String value) {
        cache.put(key,value);
    }

    @Override
    public String get(String key) {
        return  cache.get(key);
    }

    @Override
    public boolean delete(String key) {
        return cache.remove(key) != null;
    }

    @Override
    public boolean exists(String key) {
        return cache.containsKey(key);
    }

    @Override
    public Set<String> keys() {
        return Set.copyOf(cache.keySet());
    }
}
