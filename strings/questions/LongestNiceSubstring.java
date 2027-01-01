package questions;

public class LongestNiceSubstring {

    class Solution {
        public String longestNiceSubstring(String s) {
            if(s.length()<2) return "";
            boolean freq[]=new boolean[128];

            for(char ch:s.toCharArray()){
                freq[ch]=true;
            }

            for(int i=0;i<s.length();i++){
                char ch = s.charAt(i);
                freq[ch]= Character.isUpperCase(ch)?freq[Character.toLowerCase(ch)]:freq[Character.toUpperCase(ch)];

                if(!freq[ch]){
                    String left=longestNiceSubstring(s.substring(0,i));
                    String right=longestNiceSubstring(s.substring(i+1,s.length()));
                    return left.length()>=right.length()?left:right;
                }
            }

            return s;
        }
    }
}
