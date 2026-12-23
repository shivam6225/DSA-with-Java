package questions;

public class SumOfAllSubsetXORTotals {

    class Solution {
        public int subsetXORSum(int[] nums) {
            return XORSum(nums,0,0);
        }

        public int XORSum(int[] nums,int idx,int currentSum){
            if(idx==nums.length) return currentSum;

            int with = XORSum(nums,idx+1,currentSum^nums[idx]);
            int without = XORSum(nums,idx+1,currentSum);

            return with+without;
        }
    }
}
