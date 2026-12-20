package com.miniredis.core;

import com.miniredis.cache.LRUCache;
import com.miniredis.storage.KeyValueStore;

import java.util.Objects;
import java.util.Set;
public class MiniRedisEngine<K,V>    {
    private final KeyValueStore<String,String> store;

    public MiniRedisEngine(KeyValueStore<String,String> store) {
        this.store = Objects.requireNonNull(store,"store must not be null");
    }
    private void validateKey(String key) {
        if((key == null || key.isBlank())){
            throw new IllegalArgumentException("key must not be null or blank");
        }
    }

    public void put(String key,String value){
        validateKey(key);
        Objects.requireNonNull(value,"value  must not be null");
        store.put(key,value);
    }
    public void put(String key,String value,long ttlMillis){
        validateKey(key);
        Objects.requireNonNull(value,"value  must not be null");
        store.put(key,value,ttlMillis);
    }
    public String get(String key){
        validateKey(key);
        return store.get(key);
    }
    public boolean delete(String key){
        validateKey(key);
        return store.delete(key);
    }
    public boolean exists(String key){
        validateKey(key);
        return store.exists(key);
    }
    public Set<String> keys(){
        return store.keys();
    }
    public long ttl(String key){
        return store.getRemainingTtlMillis(key);
    }
}
