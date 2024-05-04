package com.kush.wc;
import java.util.*;

public class DistanceCalculator {
    private List<List<Integer>> graph;
    private int[] subtreeCount;
    private int[] subtreeSum;
    private int[] answer;
    
    public DistanceCalculator(int n, int[][] edges) {
        // Initialize adjacency list
        graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        // Construct the tree
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        // Initialize arrays for subtree counts, subtree sums, and answers
        subtreeCount = new int[n];
        subtreeSum = new int[n];
        answer = new int[n];
    }
    
    public int[] sumOfDistances() {
        dfs(0, -1);
        calculateAnswer(0, -1);
        return answer;
    }
    
    private void dfs(int node, int parent) {
        subtreeCount[node] = 1;
        for (int neighbor : graph.get(node)) {
            if (neighbor != parent) {
                dfs(neighbor, node);
                subtreeCount[node] += subtreeCount[neighbor];
                subtreeSum[node] += subtreeSum[neighbor] + subtreeCount[neighbor];
            }
        }
    }
    
    private void calculateAnswer(int node, int parent) {
        answer[node] = subtreeSum[node];
        for (int neighbor : graph.get(node)) {
            if (neighbor != parent) {
                answer[neighbor] = answer[node] - subtreeCount[neighbor] + (graph.size() - subtreeCount[neighbor]);
                calculateAnswer(neighbor, node);
            }
        }
    }
    
    public static void main(String[] args) {
        int n = 6;
        int[][] edges = {{0,1},{0,2},{2,3},{2,4},{2,5}};
        
        DistanceCalculator calculator = new DistanceCalculator(n, edges);
        
        int[] result = calculator.sumOfDistances();
        
        System.out.println("Sum of distances from each node to all other nodes:");
        System.out.println(Arrays.toString(result));
    }
}
