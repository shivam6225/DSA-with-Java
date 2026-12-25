package questions;

import java.util.*;

public class RepeatedDNASequence {

    class Solution {
        public List<String> findRepeatedDnaSequences(String s) {
            Set<String> added = new HashSet<>();
            Set<String> seen = new HashSet<>();

            int n=s.length();
            int length=10;

            for(int i=0;i<=n-length;i++){
                String st=s.substring(i,i+length);
                if(!seen.add(st)){
                    added.add(st);
                }
            }

            return new ArrayList<String>(added);
        }
    }
}
