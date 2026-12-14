package com.miniredis;

import com.miniredis.cli.RedisCli;
import com.miniredis.core.MiniRedisEngine;
import com.miniredis.storage.InMemoryStore;
import com.miniredis.storage.KeyValueStore;

import java.util.List;
public class Main {
    static void main() {
        KeyValueStore store = new InMemoryStore();
        MiniRedisEngine engine = new MiniRedisEngine(store);
        RedisCli cli = new RedisCli(engine);
        cli.start();
    }
    }
