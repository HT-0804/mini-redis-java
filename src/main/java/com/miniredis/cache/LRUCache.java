package com.miniredis.cache;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class LRUCache<K, V> {
    private final int capacity;
    private final Map<K, V> cache;

    public LRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Cache capacity must be greater than 0");
        }
        this.capacity = capacity;
        int initialCapacity = (int) Math.ceil(this.capacity / 0.75f) + 1;
        this.cache = new LinkedHashMap<>(initialCapacity, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
                return size() > capacity;
            }
        };
    }

    public void put(K key, V value) {
        cache.put(key, value);
    }

    public V get(K key) {
        return cache.get(key);
    }

    public boolean delete(K key) {
        return cache.remove(key) != null;
    }

    public boolean exists(K key) {
        return cache.containsKey(key);
    }

    public Set<K> keys() {
        return Set.copyOf(cache.keySet());
    }

    public Set<Map.Entry<K, V>> entrySet() {
        return cache.entrySet();
    }

}
