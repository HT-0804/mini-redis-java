package com.miniredis.storage;

import java.security.cert.CertPathChecker;

public record CacheEntry<V>(V value, long expiresAtMillis) {
    public static final long NO_EXPIRY = -1L;

    public static <V> CacheEntry<V> permanent(V value) {
        return new CacheEntry<>(value,NO_EXPIRY);
    }
    public static <V> CacheEntry<V> withTtl(V value,long ttlMillis) {
        if(ttlMillis  <= 0){
            throw new IllegalArgumentException("TTL must be greater than zero");
        }
        return new CacheEntry<>(value,System.currentTimeMillis()+ttlMillis);
    }
    public boolean isExpired() {
        return expiresAtMillis != NO_EXPIRY && System.currentTimeMillis() >= expiresAtMillis;
    }
};