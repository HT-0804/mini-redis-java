package com.miniredis.storage;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
public class InMemoryStore implements KeyValueStore{
    private final Map<String,String> database;

    public InMemoryStore(Map<String, String> database) {
        this.database = database;
    }
    public InMemoryStore(){
        this.database = new HashMap<>();
    }

    @Override
    public void set(String key, String value) {
            String key1 = key.toLowerCase();
            this.database.put(key1, value);
    }

    @Override
    public String get(String key) {
        String key1 = key.toLowerCase();
        return database.get(key1);
    }

    @Override
    public boolean delete(String key) {
        String key1 = key.toLowerCase();
        return database.remove(key1) != null;
    }

    @Override
    public boolean exists(String Key) {
        String key1 = Key.toLowerCase();
        return database.containsKey(key1);
    }

    @Override
    public Set<String> keys() {
        return Set.copyOf(database.keySet());
    }
}