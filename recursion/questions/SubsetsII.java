package questions;

import java.util.*;

public class SubsetsII {

    class Solution {
        List<List<Integer>> list;
        public List<List<Integer>> subsetsWithDup(int[] nums) {
            list=new ArrayList<>();
            Arrays.sort(nums);
            generate(nums,0,new ArrayList<>());
            return list;
        }

        public void generate(int[] nums,int idx,List<Integer> set){
            list.add(new ArrayList<>(set));

            for(int i=idx;i<nums.length;i++){
                if(i>idx && nums[i]==nums[i-1]){
                    continue;
                }
                set.add(nums[i]);
                generate(nums,i+1,set);
                set.removeLast();
            }

        }
    }
}
