package com.digitalbox.memorybox.datastructures;

import java.util.*;

public class MemoryGraph {

    private final Map<Long, List<Long>> adjacencyList;
    private final Map<Long, String> memoryTitles;

    public MemoryGraph() {
        this.adjacencyList = new HashMap<>();
        this.memoryTitles = new HashMap<>();
    }

    public void addMemory(Long memoryId, String title) {
        adjacencyList.putIfAbsent(memoryId, new ArrayList<>());
        memoryTitles.put(memoryId, title);
    }

    public void addConnection(Long memoryId1, Long memoryId2) {
        if (!adjacencyList.containsKey(memoryId1) || 
            !adjacencyList.containsKey(memoryId2)) {
            return;
        }
        
        if (!adjacencyList.get(memoryId1).contains(memoryId2)) {
            adjacencyList.get(memoryId1).add(memoryId2);
        }
        if (!adjacencyList.get(memoryId2).contains(memoryId1)) {
            adjacencyList.get(memoryId2).add(memoryId1);
        }
    }

    public List<Long> bfs(Long startId) {
        List<Long> visited = new ArrayList<>();
        if (!adjacencyList.containsKey(startId)) return visited;
        
        Set<Long> visitedSet = new HashSet<>();
        Queue<Long> queue = new LinkedList<>();
        
        queue.add(startId);
        visitedSet.add(startId);
        
        while (!queue.isEmpty()) {
            Long current = queue.poll();
            visited.add(current);
            
            List<Long> neighbors = adjacencyList.get(current);
            if (neighbors != null) {
                for (Long neighbor : neighbors) {
                    if (!visitedSet.contains(neighbor)) {
                        visitedSet.add(neighbor);
                        queue.add(neighbor);
                    }
                }
            }
        }
        
        return visited;
    }

    public List<Long> dfs(Long startId) {
        List<Long> visited = new ArrayList<>();
        if (!adjacencyList.containsKey(startId)) return visited;
        
        Set<Long> visitedSet = new HashSet<>();
        dfsRec(startId, visitedSet, visited);
        return visited;
    }

    private void dfsRec(Long currentId, Set<Long> visitedSet, List<Long> visited) {
        visitedSet.add(currentId);
        visited.add(currentId);
        
        List<Long> neighbors = adjacencyList.get(currentId);
        if (neighbors != null) {
            for (Long neighbor : neighbors) {
                if (!visitedSet.contains(neighbor)) {
                    dfsRec(neighbor, visitedSet, visited);
                }
            }
        }
    }

    public List<Long> getRelated(Long memoryId) {
        return adjacencyList.getOrDefault(memoryId, new ArrayList<>());
    }

    public int getVertexCount() {
        return adjacencyList.size();
    }

    public int getEdgeCount() {
        int count = 0;
        for (List<Long> neighbors : adjacencyList.values()) {
            count += neighbors.size();
        }
        return count / 2;
    }

    public String getTitle(Long memoryId) {
        return memoryTitles.getOrDefault(memoryId, "Unknown");
    }

    public Set<Long> getAllMemoryIds() {
        return adjacencyList.keySet();
    }
}