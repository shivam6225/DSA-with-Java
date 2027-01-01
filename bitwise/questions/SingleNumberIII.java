package questions;

public class SingleNumberIII {

    class Solution {
        public int[] singleNumber(int[] nums) {
            int sum=0;
            for(int num:nums){
                sum^=num;
            }

            int x=0;

            for(int num:nums){
                if(num>(num^sum)){
                    x^=num;
                }
            }

            return new int[]{x,sum^x};
        }
    }
}
