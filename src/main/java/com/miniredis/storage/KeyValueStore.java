package com.miniredis.storage;

import java.util.Set;

/******************************
 Developer Name: Harshvardhan Tibile
 Developer Contact:harshvardhantibile08@gmail.com
 Created ON: 12/14/26 9:22 PM
 Project Name: mini-redis
 ******************************/
public interface KeyValueStore {
    void set(String Key,String value);
    String get(String Key);
    boolean delete(String Key);
    boolean exists(String Key);
    Set<String> keys();
}
