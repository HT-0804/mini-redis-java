package com.miniredis.storage;

import com.miniredis.cache.LRUCache;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class InMemoryStore<K, V> implements KeyValueStore<K, V>, AutoCloseable {
    private final LRUCache<K, CacheEntry<V>> database;
    private final ReentrantLock lock = new ReentrantLock();
    private final ScheduledExecutorService cleaner;

    public InMemoryStore(int maxEntries) {
        this.database = new LRUCache<>(maxEntries);
        this.cleaner = Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, "miniredis-ttl-cleaner");
            t.setDaemon(true);
            return t;
        });
        this.cleaner.scheduleAtFixedRate(this::evictExpiredKeys, 1, 1, TimeUnit.SECONDS);
    }

    private void evictExpiredKeys() {
        lock.lock();
        try {
            List<K> expiredKeys = new ArrayList<>();
            for (Map.Entry<K, CacheEntry<V>> entry : database.entrySet()) {
                if (entry.getValue().isExpired()) {
                    expiredKeys.add(entry.getKey());
                }
            }
            for (K key : expiredKeys) {
                database.delete(key);
            }
        } finally {
            lock.unlock();
        }
    }

    @Override
    public V get(K key1) {
        lock.lock();
        try {
            CacheEntry<V> entry = database.get(key1);
            if (entry == null) {
                return null;
            }
            if (entry.isExpired()) {
                database.delete(key1);
                return null;
            }
            return entry.value();
        } finally {
            lock.unlock();
        }
    }

    @Override
    public boolean delete(K key1) {
        lock.lock();
        try {
            return database.delete(key1);
        } finally {
            lock.unlock();
        }

    }

    @Override
    public boolean exists(K key1) {
        lock.lock();
        try {
            return getRemainingTtlMillis(key1) != -2L;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void put(K key1, V value, long ttlMillis) {
        lock.lock();
        try {
            if (ttlMillis <= 0) {
                delete(key1);
                return;
            }
            this.database.put(key1, CacheEntry.withTtl(value, ttlMillis));
        } finally {
            lock.unlock();
        }
    }

    @Override
    public Set<K> keys() {
        lock.lock();
        try {
            return Set.copyOf(database.keys());
        } finally {
            lock.unlock();
        }

    }

    @Override
    public void put(K key1, V value) {
        lock.lock();
        try {
            this.database.put(key1, CacheEntry.permanent(value));
        } finally {
            lock.unlock();
        }

    }

    @Override
    public long getRemainingTtlMillis(K key) {
        lock.lock();
        try {
            CacheEntry<V> entry = database.get(key);
            if (entry == null) {
                return -2L;
            }
            if (entry.isExpired()) {
                database.delete(key);
                return -2L;
            }
            if (entry.expiresAtMillis() == CacheEntry.NO_EXPIRY) {
                return -1L;
            }
            return Math.max(0L, entry.expiresAtMillis() - System.currentTimeMillis());
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void close() {
        cleaner.shutdownNow();
    }
}