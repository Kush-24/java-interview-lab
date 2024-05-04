package com.kush.wc;

public class Interview1 {
    
    static class BinaryTree {
        BinaryTree left;
        BinaryTree right;
        int value;
        
        public BinaryTree(int val) {
            this.value = val;
        }
    }
    
    public static void main(String[] args) {
        BinaryTree bt = new BinaryTree(1);
        bt.left = new BinaryTree(2);
        bt.right = new BinaryTree(3);
        bt.left.left = new BinaryTree(4);
        bt.left.right = new BinaryTree(5);
        bt.right.left = new BinaryTree(6);
        bt.right.right = new BinaryTree(7);
        int totalDist = findDistanceForNodes(2, 5, bt);
        System.out.println("Total distance: " + totalDist);
    }
    
    private static int findDistanceForNodes(int i, int j, BinaryTree root) {
        if (root == null) return -1; // Return -1 if root is null
        
        // Find the LCA (Lowest Common Ancestor) of nodes i and j
        BinaryTree lca = findLCA(root, i, j);
        
        // If either of the nodes doesn't exist in the tree, return -1
        if (lca == null) return -1;
        
        // Find the distance from lca to node i
        int distToI = findDistanceFromRoot(lca, i);
        
        // Find the distance from lca to node j
        int distToJ = findDistanceFromRoot(lca, j);
        
        // Return the sum of distances from lca to nodes i and j
        return distToI + distToJ;
    }
    
    private static BinaryTree findLCA(BinaryTree root, int i, int j) {
        if (root == null || root.value == i || root.value == j) {
            return root;
        }
        
        BinaryTree leftLCA = findLCA(root.left, i, j);
        BinaryTree rightLCA = findLCA(root.right, i, j);
        
        // If i and j are present in different subtrees of root
        if (leftLCA != null && rightLCA != null) {
            return root;
        }
        
        // Otherwise, return the non-null subtree root
        return (leftLCA != null) ? leftLCA : rightLCA;
    }
    
    private static int findDistanceFromRoot(BinaryTree root, int target) {
        if (root == null) return -1; // Return -1 if root is null
        
        // If target is found at root, return 0
        if (root.value == target) return 0;
        
        // Recursively search for target in left and right subtrees
        int leftDist = findDistanceFromRoot(root.left, target);
        int rightDist = findDistanceFromRoot(root.right, target);
        
        // If target is present in the left subtree, add 1 to the distance from left subtree
        if (leftDist >= 0) return leftDist + 1;
        
        // If target is present in the right subtree, add 1 to the distance from right subtree
        if (rightDist >= 0) return rightDist + 1;
        
        // If target is not present in both subtrees, return -1
        return -1;
    }
}
