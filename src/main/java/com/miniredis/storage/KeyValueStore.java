package com.miniredis.storage;

import java.util.Set;
public interface KeyValueStore<K,V> {
    V get(K Key);
    boolean delete(K key);
    boolean exists(K key);
    void put(K key, V Value, long ttlMillis);
    Set<K> keys();
    void put(K key ,V Value);
    long getRemainingTtlMillis(K key);
}
