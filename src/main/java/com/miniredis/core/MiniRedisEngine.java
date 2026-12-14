package com.miniredis.core;

import com.miniredis.storage.KeyValueStore;

import java.util.Objects;

/******************************
 Developer Name: Harshvardhan Tibile
 Developer Contact:harshvardhantibile08@gmail.com
 Created ON: 12/14/26 9:35 PM
 Project Name: mini-redis
 ******************************/
public class MiniRedisEngine {
    private final KeyValueStore store;

    public MiniRedisEngine(KeyValueStore store) {
        this.store = Objects.requireNonNull(store,"store must not be null");
    }
    public void Set(String Key,String Value){
        store.set(Key,Value);
    }
    public String Get(String Key){
        return store.get(Key);
    }
    public boolean delete(String Key){
        return store.delete(Key);
    }
    public boolean exits(String Key){
        return store.exists(Key);
    }
}
