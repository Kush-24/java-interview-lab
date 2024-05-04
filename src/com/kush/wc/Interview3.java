package com.kush.wc;
import java.util.*;


public class Interview3 {
    public int[] sumOfDistancesInTree(int n, int[][] edges) {
        // Step 1: Construct adjacency list representing the tree
        List<List<Integer>> tree = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            tree.get(u).add(v);
            tree.get(v).add(u);
        }
        
        for(List<Integer> list:tree)
           System.out.println(list);
        
        // Step 2: Perform depth-first search to calculate subtreeCount and subtreeSum
        int[] subtreeCount = new int[n];
        int[] subtreeSum = new int[n];
        dfs(tree, 0, -1, subtreeCount, subtreeSum);
        
        // Step 3: Calculate the answer for each node
        int[] answer = new int[n];
        answer[0] = subtreeSum[0]; // Distance sum of the root node is the subtreeSum itself
        
        // Calculate answer for other nodes using parent-child relationships
        for (int i = 1; i < n; i++) {
            answer[i] = answer[i - 1] - subtreeCount[i] + (n - subtreeCount[i]);
        }
        
        return answer;
    }
    
    // Depth-first search to calculate subtreeCount and subtreeSum
    private void dfs(List<List<Integer>> tree, int node, int parent, int[] subtreeCount, int[] subtreeSum) {
        subtreeCount[node] = 1;
        for (int child : tree.get(node)) {
            if (child != parent) {
                dfs(tree, child, node, subtreeCount, subtreeSum);
                subtreeCount[node] += subtreeCount[child];
                subtreeSum[node] += subtreeSum[child] + subtreeCount[child];
            }
        }
    }
    
    public static void main(String[] args) {
        Interview3 solution = new Interview3();
        int n = 6;
        int[][] edges = {{0,1},{0,2},{2,3},{2,4},{2,5}};
        int[] result = solution.sumOfDistancesInTree(n, edges);
        System.out.println(Arrays.toString(result)); // Output: [8,12,6,10,10,10]
    }
}
