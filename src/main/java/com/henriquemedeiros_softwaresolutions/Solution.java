package com.henriquemedeiros_softwaresolutions;

import java.util.HashMap;
import java.util.Map;

public class Solution {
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
