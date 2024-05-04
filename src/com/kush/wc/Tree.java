package com.kush.wc;


public class Tree {
	 static class BinaryTree {
	        BinaryTree left;
	        BinaryTree right;
	        int value;
	        
	        public BinaryTree(int val) {
	            this.value = val;
	        }
	    }
	 
	 static class Pair{
		 BinaryTree head;
		 BinaryTree tail;
		 public Pair(BinaryTree head,BinaryTree tail) {
			 this.head=head;
			 this.tail=tail;
	        }
		 public Pair() {}
	 }
	    
	    public static void main(String[] args) {
	        BinaryTree bt = new BinaryTree(4);
	        bt.left = new BinaryTree(2);
	        bt.right = new BinaryTree(6);
	        bt.left.left = new BinaryTree(1);
	        bt.left.right = new BinaryTree(3);
	        bt.right.left = new BinaryTree(5);
	        bt.right.right = new BinaryTree(7);
	         Pair ans=flattenBST(bt);
	         System.out.println("Completed..."+ans.head.value+" "+ans.tail.value);
	         BinaryTree head=ans.head;
	         while(head!=null) {
	        	 System.out.println(head.value);
	        	 head=head.right;
	         }
	    }

		private static Pair flattenBST(BinaryTree bt) {
			if(bt ==null) {
				return null;
			}
			
			if(bt.left == null && bt.right == null) {
				return new Pair(bt,bt);
			}
			Pair left=flattenBST(bt.left);
			Pair right=flattenBST(bt.right);
			
			if(left !=null && right!=null) {
				left.tail.right=bt;
				bt.right=right.head;
				return new Pair(left.head,right.tail);
			}else if (left!=null && right ==null) {
				left.tail.right=bt;
				return new Pair(left.head,bt);
			}else {
				bt.right=right.head;
				return new Pair(bt,right.tail);
			}
		}
	    
}
