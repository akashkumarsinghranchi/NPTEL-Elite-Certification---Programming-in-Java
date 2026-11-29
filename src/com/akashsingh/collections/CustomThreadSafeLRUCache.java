package com.akashsingh.collections;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * Thread-Safe O(1) Least Recently Used (LRU) Cache implementing modern Java concurrency primitives.
 * Author: Akash Kumar Singh (SBU Ranchi)
 */
public class CustomThreadSafeLRUCache<K, V> {
    private final int capacity;
    private final Map<K, V> map;
    private final ReentrantReadWriteLock rwLock = new ReentrantReadWriteLock();

    public CustomThreadSafeLRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new LinkedHashMap<K, V>(capacity, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
                return size() > CustomThreadSafeLRUCache.this.capacity;
            }
        };
    }

    public V get(K key) {
        rwLock.writeLock().lock();
        try {
            return map.get(key);
        } finally {
            rwLock.writeLock().unlock();
        }
    }

    public void put(K key, V value) {
        rwLock.writeLock().lock();
        try {
            map.put(key, value);
        } finally {
            rwLock.writeLock().unlock();
        }
    }

    public int size() {
        rwLock.readLock().lock();
        try {
            return map.size();
        } finally {
            rwLock.readLock().unlock();
        }
    }
}
