package com.kush.wc;

import java.util.*;

public class SubstringsOfVariableLength {
    public static void main(String[] args) {
        String s = "baaabbcbcca";
        int cnt=findAllSubstrings(s,2);
        System.out.println("Answer: "+cnt);
        
    }

    public static int findAllSubstrings(String s,int k) {
        int n = s.length();
        int ans=1;
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                String substring = s.substring(i, i + len);
                System.out.println(substring);
                if(!containsAtMostKDistinctChars(substring,k)) {
                	return ans;
                }
            }
            ans=len;
        }
        return ans;
    }
    
    public static boolean containsAtMostKDistinctChars(String s, int k) {
        Set<Character> distinctChars = new HashSet<>();
        for (char c : s.toCharArray()) {
            distinctChars.add(c);
            if (distinctChars.size() > k) {
                return false;
            }
        }
        return true;
    }
}
