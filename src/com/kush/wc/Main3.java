package com.kush.wc;

import java.util.*;

public class Main3 {
	
	public static void main(String[] args) {
//		int arr[]= {5,6,1,2,3,4,5,4,3,2,0,1,2,3,-2,4};
//		highestMountain(arr);
//		int arr1[]= {5,4,3,2,1};
//		minSwaps(arr1);
//		subSet("abc","");
//		uniqueSubstring("prateekbhaiya");
//		minSubstring("helloworld","lol");
		
		int arr2[]= {7,9,10,1,2,3,4,5,6};
		findValue(arr2,4);
		
		generateBracket(3,3,"");
	}
	
	private static void generateBracket(int open, int close, String op) {
		//System.out.println(open +" "+close +" "+op);
		if (open == 0 && close == 0) {
			System.out.println(op);
			return;
		}

		if (open > 0) {
			generateBracket(open - 1, close, op + "(");
		}
		if (close > open) {
			generateBracket(open, close - 1, op + ")");

		}
		return;
	}

	private static void findValue(int[] arr2, int target) {
		System.out.println("findValue");

		int st=0,end=arr2.length-1;
		int ans=0;
		while (st <= end) {
			int mid = st + (end - st) / 2;
			if (arr2[mid] == target) {
				System.out.println("Found Answer :" + mid);
				return;
			} else if (arr2[mid] < target) {
				// mid...end is sorted or not
				System.out.println("got here arr[2] < target:" + mid);
				if (arr2[mid] < arr2[end] && arr2[mid] < target) {
					st = mid + 1;
				} else {
					end = mid - 1;
				}
			} else {
				// if st....mid is sorted
				if (arr2[st] < arr2[mid] && arr2[mid] > target) {
					st = mid + 1;
				} else {
					end = mid - 1;
				}
			}
		}
		System.out.println(ans);
	}

	private static void minSubstring(String big, String small) {
		Map<Character, Integer> bg = new HashMap<>();
		Map<Character, Integer> sml = new HashMap<>();
		for (int i = 0; i < small.length(); i++)
			sml.put(small.charAt(i), sml.getOrDefault(small.charAt(i), 0) + 1);

		int st = 0, end = 0;
		int cnt = 0;
		while (end < big.length()) {
			char ch = big.charAt(end);
			bg.put(ch, bg.getOrDefault(ch, 0) + 1);
			if (sml.containsKey(ch) && bg.containsKey(ch) && sml.get(ch) >= bg.get(ch)) {
				System.out.println("ch : " + ch);
				cnt++;
			}
			if (cnt == small.length()) {
				//shrink the window
				while(st < end && cnt == small.length()) {
					char chh = big.charAt(st);
					bg.remove(chh);
					if (sml.containsKey(chh) && bg.containsKey(chh) && sml.get(chh) >= bg.get(chh)) {
						cnt--;
					}
				}
				cnt = 0;
			}
			end++;
		}
	}

	private static void uniqueSubstring(String str) {
		Map<Character,Integer> map=new HashMap<>();
		int st=0,end=0;
		int maxLen=0;
		String ans="";
		while(end < str.length()) {
			char ch=str.charAt(end);
			if(map.containsKey(ch)) {
				if(maxLen < end - st + 1) {
					maxLen=end - st + 1;
					ans=str.substring(st,end);
				}
				int pi=map.get(ch);
				if(pi > st)
				   st=pi+1;
			}
			map.put(ch,end);
			end++;
		}
		System.out.println(ans+" "+st+" "+end);
	}

	private static void subSet(String in, String op) {
		if(in.length() == 0) {
			System.out.println(op);
			return;
		}
		char ch=in.charAt(0);
		in=in.substring(1);
		subSet(in,op+ch);
		subSet(in,op);
	}

	public static int minSwaps(int[] nums) {
		int len = nums.length;
		HashMap<Integer, Integer> map = new HashMap<>();
		for (int i = 0; i < len; i++)
			map.put(nums[i], i);

		Arrays.sort(nums);

		// To keep track of visited elements. 
		boolean[] visited = new boolean[len];
		Arrays.fill(visited, false);

		// Initialize result
		int ans = 0;
		for (int i = 0; i < len; i++) {

			// already swapped and corrected or
			// already present at correct pos ignore
			if (visited[i] || map.get(nums[i]) == i)
				continue;

			int j = i, cycle_size = 0;
			while (!visited[j]) {
				visited[j] = true;

				// move to next node
				j = map.get(nums[j]);
				cycle_size++;
			}

			// Update answer by adding current cycle.
			if (cycle_size > 0) {
				ans += (cycle_size - 1);
			}
		}
		System.out.println("Minimum Swaps::"+ans);
		return ans;
	} 


	private static void highestMountain(int[] arr) {
		int max = Integer.MIN_VALUE;
		for (int i = 1; i < arr.length - 1; i++) {
			if (arr[i - 1] < arr[i] && arr[i + 1] < arr[i]) {
				// found peak
				int cnt = 1, ind = i;
				while (ind > 0 && arr[ind - 1] < arr[ind]) {
					cnt++;
					ind--;
				}
				while (i < arr.length - 1 && arr[i + 1] < arr[i]) {
					cnt++;
					i++;
				}
				max = Math.max(max, cnt);
			}
		}
		System.out.println("Height ::" + max);
	}
}
