package com.kush.wc;

import java.util.PriorityQueue;

public class RunningMedian {
	static float median = 0;
	static PriorityQueue<Integer> right = new PriorityQueue<>(); //minimum heap
	static PriorityQueue<Integer> left = new PriorityQueue<>((a, b) -> b - a); //max head

	public static void main(String[] args) {
		int arr[] = { 10, 5, 2, 3, 0, 12, 18, 20, 22 };
		for (int val : arr) {
			RunningMedian(val);
		}
	}

	private static void RunningMedian(int val) {
		int ls=left.size(),rs=right.size();
		
		if(ls > rs) {
			if(val > median) {
				right.add(val);
			}else {
				//shift values
				right.add(left.poll());
				left.add(val);
			}
			median = ((left.peek() == null ? 0 : left.peek()) + (right.peek() == null ? 0:right.peek())) / 2;
		}else if( ls < rs) {
			if(val > median) {
				left.add(right.poll());
				right.add(val);
			}else {
				left.add(val);
			}
			median = ((left.peek() == null ? 0 : left.peek()) + (right.peek() == null ? 0:right.peek())) / 2f;
		} else {
			if(val > median) {
				right.add(val);
				median=right.peek();
			}else {
				left.add(val);
				median=left.peek();
			}
		}
		
		System.out.println(val+" <=> "+median);
		System.out.println(left+" "+right+"\n");
	}
}
