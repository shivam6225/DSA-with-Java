package questions;

public class NumberOf1Bits {
    class Solution {
        public int hammingWeight(int n) {
            int set=0;
            while(n!=0){
                set++;
                n&=(n-1);
            }
            return set;
        }
    }
}
