package com.kush.wc;
import java.util.*;

class Program {
	
	public static void main(String[] args) {
		int value = maxSubsetSumNoAdjacent(new int[] { 75, 105, 120, 75, 90, 135 });
		System.out.println(value);

		int[] array = { 3, 7, 4, 6, 5 };
		System.out.println(maxSubsetSumNoAdjacent(array));
	}
  public static int maxSubsetSumNoAdjacent(int[] array) {
     int dp[]=new int[array.length];
     int ans= utils(array,0,dp);
      System.out.println(Arrays.toString(dp));
      return ans;
  }
  private static int utils(int arr[], int ind, int dp[]) {
      if (ind >= arr.length) return 0;
      if (dp[ind] != 0) return dp[ind]; // Return if already computed

      int take = arr[ind] + utils(arr, ind + 2, dp);
      int notTake = utils(arr, ind + 1, dp);
      dp[ind] = Math.max(take, notTake); // Store the result in dp array
      return dp[ind];
  }
}
