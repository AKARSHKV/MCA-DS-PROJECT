package com.digitalbox.memorybox.datastructures;

import com.digitalbox.memorybox.model.Memory;

import java.util.LinkedHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * A small least-recently-used cache for recently opened memories.
 * The eldest entry is removed automatically when the cache reaches capacity.
 */
public class RecentMemoryCache {

    private final int capacity;
    private final Map<Long, Memory> memories;

    public RecentMemoryCache(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be at least 1");
        }
        this.capacity = capacity;
        this.memories = new LinkedHashMap<>(capacity, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Long, Memory> eldest) {
                return size() > RecentMemoryCache.this.capacity;
            }
        };
    }

    /** Add or refresh a memory in the recent list. */
    public void record(Memory memory) {
        if (memory == null || memory.getId() == null) {
            throw new IllegalArgumentException("Memory and its ID are required");
        }
        memories.put(memory.getId(), memory);
    }

    /** Return a memory and mark it as recently used. */
    public Optional<Memory> find(Long id) {
        return Optional.ofNullable(memories.get(id));
    }

    /** Return memories from most recently used to least recently used. */
    public List<Memory> newestFirst() {
        List<Memory> result = new ArrayList<>(memories.values());
        Collections.reverse(result);
        return result;
    }

    public int size() {
        return memories.size();
    }

    public void clear() {
        memories.clear();
    }
}
