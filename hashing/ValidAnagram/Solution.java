package com.henriquemedeiros_softwaresolutions;

import java.util.HashMap;
import java.util.Map;

public class Solution {

    /**
     * Problem: Valid Anagram
     * Source: https://leetcode.com/problems/valid-anagram/
     *
     * Approach:
     * I'm using a HashMap to count the frequency of each character
     * in the first string named 's'. then I check the second string, decrementing the corresponding  frequencies of characters as they appear.
     * Return false if a character is missing or its frequency has already reached zero or the Strings don't have the same size matching their length().
     *
     * Time Complexity: O(n)
     * Space Complexity: O(k), where k is the number of
     * distinct characters in the first string.
     */


    public boolean isAnagram(String s, String t) {
            int lettersInCommon = 0;
            Map<Character, Integer> frequencies = new HashMap<>();//Hey you! Yes, you! Think of this HashMap as key/value = letter/times_it_appears

            if(s.length()!=t.length()){
                return false;
            }

            for(int i=0; i<s.length(); i++){     //i=0 j=2
                frequencies.put(s.charAt(i),
                frequencies.getOrDefault(s.charAt(i), 0) + 1);
            }

            for(int j = 0; j< t.length(); j++){
                if(frequencies.containsKey(t.charAt(j)) && frequencies.get(t.charAt(j))>0){
                    frequencies.put(t.charAt(j), frequencies.get(t.charAt(j)) -1);
                }else{
                    return false;
                }
            }
            return true;
        }
    }
