package questions;

public class TargetSum {

    class Solution {
        public int findTargetSumWays(int[] nums, int target) {
            return generate(nums,0,target);
        }

        public int generate(int[] nums,int index,int target){
            if(index==nums.length){
                if(target==0){
                    return 1;
                }
                else return 0;
            }
            return generate(nums,index+1,target-nums[index]) + generate(nums,index+1,target+nums[index]);
        }
    }
}
