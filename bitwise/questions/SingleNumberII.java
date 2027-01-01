package questions;

public class SingleNumberII {

    class Solution {
        public int singleNumber(int[] nums) {
            int seenOnce=0;
            int seenTwice=0;

            for(int num:nums){
                seenOnce=(num^seenOnce)&(~seenTwice);
                seenTwice=(num^seenTwice)&(~seenOnce);
            }

            return seenOnce;
        }
    }
}
