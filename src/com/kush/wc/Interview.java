package com.kush.wc;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;



 class Singeleton{
	private static Singeleton instance;
	
}
class Stack {
	int peek;
	List<Integer> list = null;

	public Stack() {
		peek = -1;
		list = new ArrayList<>();
	}

	public void push(int val) {
		list.add(val);
		peek++;
	}

	public int peek() {
		if (peek < 0)
			return -1;

		return list.get(peek);
	}

	public void pop() {
		// we can remove the last char
		list.remove(list.size() - 1);
		peek--;
	}
}

public class Interview {
public static void main(String[] args) {
       //permutationString("ABCDE","");
      // longestSubString("ABDEFGABEF");
	 int arr[]={3, 30, 34, 5, 9};
	 List<String> list=new ArrayList<>();
	 list.add("3");
	 list.add("30");
	 list.add("34");
	 list.add("5");
	 list.add("9");
	 //String ans= makeLargestNumberr(list);
	 String ans= makeLargestNumber(arr,1,"3");

	 System.out.println(ans);
	
	Stack st=new Stack();
	st.push(3);
	st.push(6);
	st.push(54);
	System.out.println(st.peek());//54
	st.push(32);
	System.out.println(st.peek());//32
	st.pop();
	st.pop();
	System.out.println(st.peek());//6       
}
/*
// 34 30 // 3 30 
// 30 34

// 3 30 = 330
// 30 3 = 303  
  
// {3, 30, 34, 5, 9} 
//  9 , 5, 34 , 3, 30
 * 
 * [3,5,9,30,34]
 * 
 // 3 30 = 330 
 // 330 34 
 // 34330 
 // 5 34 3 3 0 
 // 30 3 34 5 9 
 //
 */


private static String makeLargestNumberr(List<String> list) {
	Collections.sort(list,(a,b) -> Integer.valueOf(a+b) - Integer.valueOf(b+a));
	String ans="";
	for(int i=list.size()-1;i>=0;i--) {
		ans+=list.get(i);
	}
	return ans;
}

private static String makeLargestNumber(int[] arr,int ind,String ans) {
	if(ind >= arr.length) {
		return ans;
	}
	 String res=compareValues(ans,arr[ind]+"");
	 System.out.println(ans+" "+arr[ind]+" "+res);
	 return makeLargestNumber(arr,ind+1,res);
}

private static String compareValues(String a, String b) {
	int first=Integer.valueOf(a+b);
	int second=Integer.valueOf(b+a);
	return first > second ? a+b:b+a;
}
















/*
 * For "ABDEFGABEF", the longest substrings are "ABDEFG"
 * "ABDEFG" A found in string move to next index of A as A is already present in substring answer. 
 * "BDEFGA"
 * "DEFGAB"
 * 
 */

private static void longestSubString(String str) {
	if(str.length() ==0) return;
	
	int st=0,end=0;
	int max=Integer.MIN_VALUE;
	String ans="";
	while (st <= end && end < str.length()) {
		int ind = isCharPresent(str.charAt(end), ans);
		//char is not present in main string
		if (ind == -1) {
			ans += str.charAt(end);
		} else {
			if(ans.length() >= max) {
				max=Math.max(max, ans.length()); //6
				System.out.println(ans);
			}
			ans=str.substring(st,end);	
			st=ind+1;
		}
		end++;
	}
	
	
}


private static int isCharPresent(char cha, String str) {
 for(int i=0;i<str.length();i++) {
	 if(str.charAt(i) == cha)
		 return i;
 }
 return -1;
}

private static void permutationString(String op,String ip) {
	if(op.length() == 0) {
		System.out.println(ip);
		return;
	}
	
	for(int i=0;i<op.length();i++) {
		char ch=op.charAt(i); //take i char
		//remove ith char from the remaining string
		String rem=op.substring(0,i) + op.substring(i+1,op.length());
		permutationString(rem, ip+ch);
	}
	return ;
}




}
