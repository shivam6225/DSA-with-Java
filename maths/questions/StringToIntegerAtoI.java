package questions;

public class StringToIntegerAtoI {

    class Solution {
        public int myAtoi(String s) {
            int sign=1;
            boolean seen=false;

            int n=0;

            for(char ch:s.toCharArray()){
                if(ch==' '){
                    if(seen){
                        break;
                    }
                }
                else if(ch=='-' && !seen){
                    sign=-1;
                    seen=true;
                }
                else if(ch=='+' && !seen){
                    seen=true;
                }
                else if(ch>='0' && ch<='9'){
                    if((n>Integer.MAX_VALUE/10)||
                            (n==Integer.MAX_VALUE/10 &&
                                    (ch-'0')>Integer.MAX_VALUE%10)){
                        return sign==-1?Integer.MIN_VALUE:Integer.MAX_VALUE;
                    }
                    n=(n*10+(ch-'0'));
                    seen=true;
                }
                else{
                    break;
                }
            }

            return n*sign;
        }
    }
}
