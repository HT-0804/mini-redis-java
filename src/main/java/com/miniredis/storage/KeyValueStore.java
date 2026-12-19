package com.miniredis.storage;

import java.util.Set;
public interface KeyValueStore<K,V> {
    V get(K Key);
    boolean delete(K Key);
    boolean exists(K Key);
    void put(K key, V Value, long ttlMillis);
    Set<K> keys();
}
