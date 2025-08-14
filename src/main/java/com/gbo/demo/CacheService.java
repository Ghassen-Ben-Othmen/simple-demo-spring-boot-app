package com.gbo.demo;

import java.util.Map;

import org.springframework.stereotype.Service;


@Service
public class CacheService {
    private final Map<String, String> cache;

    public CacheService() {
        this.cache = new java.util.HashMap<>();
    }

    public String get(String key) throws Exception {

        if (!this.cache.containsKey(key)) {
            throw new Exception("Key not found in cache");
        }

        return this.cache.get(key);
    }

    public void put(String key, String value) {
        this.cache.put(key, value);
    }
}
