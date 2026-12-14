package com.miniredis.storage;

import java.util.Map;
import java.util.Set;

/******************************
 Developer Name: Harshvardhan Tibile
 Developer Contact:harshvardhantibile08@gmail.com
 Created ON: 12/14/26 9:25 PM
 Project Name: mini-redis
 ******************************/
public class InMemoryStore implements KeyValueStore{
    private final Map<String,String> database;

    public InMemoryStore(Map<String, String> database) {
        this.database = database;
    }
    @Override
    public void set(String Key, String value) {
        this.database.put(Key, value);
    }

    @Override
    public String get(String Key) {
        return database.get(Key);
    }

    @Override
    public boolean delete(String Key) {
        return database.remove(Key) != null;
    }

    @Override
    public boolean exists(String Key) {
        return database.containsKey(Key);
    }

    @Override
    public Set<String> keys() {
        return Set.copyOf(database.keySet());
    }
}