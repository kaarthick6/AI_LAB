package com.kaarthick.projects;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class RomaniaGraphService {

    static class Edge {
        String destination;
        int cost;

        Edge(String dest, int cost) {
            this.destination = dest;
            this.cost = cost;
        }
    }

    private final Map<String, List<Edge>> graph = new HashMap<>();

    public RomaniaGraphService() {
        buildGraph();
    }

    private void addEdge(String from, String to, int cost) {
        graph.computeIfAbsent(from, k -> new ArrayList<>()).add(new Edge(to, cost));
        graph.computeIfAbsent(to, k -> new ArrayList<>()).add(new Edge(from, cost)); // undirected
    }

    private void buildGraph() {
        addEdge("Arad", "Zerind", 75);
        addEdge("Zerind", "Oradea", 71);
        addEdge("Oradea", "Sibiu", 151);
        addEdge("Arad", "Sibiu", 140);
        addEdge("Arad", "Timisoara", 118);
        addEdge("Timisoara", "Lugoj", 111);
        addEdge("Lugoj", "Mehadia", 70);
        addEdge("Mehadia", "Drobeta", 75);
        addEdge("Drobeta", "Craiova", 120);
        addEdge("Craiova", "Pitesti", 138);
        addEdge("Craiova", "Rimnicu Vilcea", 146);
        addEdge("Sibiu", "Rimnicu Vilcea", 80);
        addEdge("Sibiu", "Fagaras", 99);
        addEdge("Fagaras", "Bucharest", 211);
        addEdge("Rimnicu Vilcea", "Pitesti", 97);
        addEdge("Pitesti", "Bucharest", 101);
        addEdge("Bucharest", "Giurgiu", 90);
        addEdge("Bucharest", "Urziceni", 85);
        addEdge("Urziceni", "Hirsova", 98);
        addEdge("Hirsova", "Eforie", 86);
        addEdge("Urziceni", "Vaslui", 142);
        addEdge("Vaslui", "Iasi", 92);
        addEdge("Iasi", "Neamt", 87);
    }

    public List<String> getAllCities() {
        return new ArrayList<>(graph.keySet());
    }

    public List<String> bfs(String start) {
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        List<String> result = new ArrayList<>();
        queue.offer(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            if (!visited.contains(current)) {
                result.add(current);
                visited.add(current);
                for (Edge edge : graph.get(current)) {
                    if (!visited.contains(edge.destination)) {
                        queue.offer(edge.destination);
                    }
                }
            }
        }
        return result;
    }

    public List<String> dfs(String start) {
        Set<String> visited = new HashSet<>();
        Stack<String> stack = new Stack<>();
        List<String> result = new ArrayList<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            String current = stack.pop();
            if (!visited.contains(current)) {
                result.add(current);
                visited.add(current);
                for (Edge edge : graph.get(current)) {
                    if (!visited.contains(edge.destination)) {
                        stack.push(edge.destination);
                    }
                }
            }
        }
        return result;
    }

    public Map<String, Object> dijkstra(String source, String destination) {
        Map<String, Integer> dist = new HashMap<>();
        Map<String, String> prev = new HashMap<>();
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e.cost));

        for (String city : graph.keySet()) dist.put(city, Integer.MAX_VALUE);
        dist.put(source, 0);
        pq.offer(new Edge(source, 0));

        while (!pq.isEmpty()) {
            Edge current = pq.poll();
            String u = current.destination;
            for (Edge neighbor : graph.get(u)) {
                int alt = dist.get(u) + neighbor.cost;
                if (alt < dist.get(neighbor.destination)) {
                    dist.put(neighbor.destination, alt);
                    prev.put(neighbor.destination, u);
                    pq.offer(new Edge(neighbor.destination, alt));
                }
            }
        }

        List<String> path = new ArrayList<>();
        for (String at = destination; at != null; at = prev.get(at)) path.add(at);
        Collections.reverse(path);

        Map<String, Object> result = new HashMap<>();
        result.put("path", path);
        result.put("cost", dist.get(destination));
        return result;
    }
}
