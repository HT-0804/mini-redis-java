package com.miniredis;


import com.miniredis.cli.RedisCli;
import com.miniredis.core.MiniRedisEngine;
import com.miniredis.storage.InMemoryStore;

public class Main {
    static void main() {
        InMemoryStore<String, String> store = new InMemoryStore<>(3);
        MiniRedisEngine engine = new MiniRedisEngine<>(store);
        RedisCli cli = new RedisCli(engine);
        cli.start();
    }
}