package com.miniredis.cache;

import com.miniredis.storage.KeyValueStore;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class LRUCache<K, V> implements KeyValueStore {
    private final int capacity ;
    private final Map<K,V> cache;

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
    public Object get(Object Key) {
        return null;
    }

    @Override
    public boolean delete(Object Key) {
        return false;
    }

    @Override
    public boolean exists(Object Key) {
        return false;
    }

    @Override
    public void put(Object key, Object Value, long ttlMillis) {

    }

    @Override
    public Set keys() {
        return Set.of();
    }
}
