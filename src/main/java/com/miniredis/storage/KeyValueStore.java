package com.miniredis.storage;

import java.util.Set;
public interface KeyValueStore {
    void set(String Key,String value);
    String get(String Key);
    boolean delete(String Key);
    boolean exists(String Key);

    Set<String> keys();
}
