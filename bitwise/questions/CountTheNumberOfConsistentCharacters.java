package questions;

public class CountTheNumberOfConsistentCharacters {

    class Solution {
        public int countConsistentStrings(String allowed, String[] words) {
            boolean[] map=new boolean[26];

            for(char ch:allowed.toCharArray()){
                map[ch-'a']=true;
            }

            int count=0;

            for(String word:words){
                count++;
                for(char ch:word.toCharArray()){
                    if(!map[ch-'a']){
                        count--;
                        break;
                    }
                }
            }

            return count;
        }
    }
}
