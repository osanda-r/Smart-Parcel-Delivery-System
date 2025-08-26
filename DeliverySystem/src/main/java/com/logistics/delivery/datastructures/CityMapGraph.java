/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.logistics.delivery.datastructures;

/**
 *
 * @author LapMaster
 */

import java.util.*;


//graph using adjacency list to model city zones and roads
public class CityMapGraph {
    //each zone maps to a list of edges(rodes to other zones)
    private final Map<String, List<Edge>> adjacencyList = new HashMap<>();
    

    //represents a road to another zone with a travel time
    public static class Edge {
        String destination;
        int weight; // ttavel time in minutes

        public Edge(String destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    //add a new zone to the graph(node)
    public void addZone(String zone) {
        adjacencyList.putIfAbsent(zone, new ArrayList<>());
    }

    //add a road between two zones(edge)
    public void addRoad(String source, String destination, int weight) {
        adjacencyList.get(source).add(new Edge(destination, weight));
        adjacencyList.get(destination).add(new Edge(source, weight));//undirected
    }

    
    //dijkstra's algorithm for find shortest travel times form start zone to all others
    public Map<String, Integer> shortestPath(String start) {
        Map<String, Integer> distances = new HashMap<>(); //Calculates shortest travel times from start zone to all others
        PriorityQueue<Node> pq = new PriorityQueue<>();

        //initialize all distances to infinity
        adjacencyList.keySet().forEach(zone -> distances.put(zone, Integer.MAX_VALUE));
        distances.put(start, 0);
        pq.add(new Node(start, 0));

        //main algorithem loop(get closest zone from priority queue)
        while (!pq.isEmpty()) {
            Node current = pq.poll();
            for (Edge edge : adjacencyList.get(current.zone)) {
                int newDist = current.distance + edge.weight;
                if (newDist < distances.get(edge.destination)) {
                    distances.put(edge.destination, newDist);
                    pq.add(new Node(edge.destination, newDist));
                }
            }
        }
        return distances;
    }

    //Used in priority queue to track zones and their distances
    private static class Node implements Comparable<Node> {
        String zone;
        int distance;

        public Node(String zone, int distance) {
            this.zone = zone;
            this.distance = distance;
        }

        @Override
        //Used in priority queue to track zones and their distances
        public int compareTo(Node other) {
            return Integer.compare(this.distance, other.distance);
        }
    }
}

