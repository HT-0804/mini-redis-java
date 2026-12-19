package com.miniredis.storage;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
public class InMemoryStore<K,V> implements KeyValueStore{
    private final Map<String,String> database;

    public InMemoryStore(Map<String, String> database) {
        this.database = database;
    }
    public InMemoryStore(){
        this.database = new HashMap<>();
    }
    @Override
    public void set(K key1, V value) {
            this.database.put(key1, value);
    }

    @Override
    public V get(K key1) {
        return (V) database.get(key1);
    }

    @Override
    public boolean delete(K key1) {

        return database.remove(key1) != null;
    }

    @Override
    public boolean exists(K Key) {
        return database.containsKey(key1);
    }

    @Override
    public void put(Object key, long ttlMillis) {

    }

    @Override
    public Set<K> keys() {
        return (Set<K>) Set.copyOf(database.keySet());
    }
}