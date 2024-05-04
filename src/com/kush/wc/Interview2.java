package com.kush.wc;
import java.util.*;


public class Interview2 {
	public static void main(String[] args) {
		int arr[] = {1,2,3,1,1,2,2,1,3,2,1};
		//System.out.println(Arrays.toString(arr));
		String cron="";
		generatePossibleCrons("");
	}
	
/*
 * /15 0 1,15 * 1-5 /usr/bin/find
 * 
minute 0 15 30 45
hour 0
day of month: 1 15
month: 1 2 3 4 5 6 7 8 9 10 11 12
day of week: 1 2 3 4 5
command: /usr/bin/find
*/
	
	private static void generatePossibleCrons(String string) {
        String[] fields = string.split("\\s+");
        String[] labels = {"minute", "hour", "day of month", "month", "day of week", "command"};
        
        String min=fields[0];
        
        if(min.contains("*/")) {
        	
        }else if (min.contains("*")) {
        	
        }else if (min.contains("-")) {
        	
        }else if (min.contains(",")) {
        	
        }
   
        

	}
}
