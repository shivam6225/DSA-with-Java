package questions;

import java.util.*;

public class SubSets {

    class Solution {
        List<List<Integer>> list;
        public List<List<Integer>> subsets(int[] nums) {
            list=new ArrayList<>();
            generate(nums,0,new ArrayList<>());
            return list;
        }

        public void generate(int[] nums,int idx,List<Integer> set){
            if(nums.length==idx){
                list.add(new ArrayList<>(set));
                return;
            }
            set.add(nums[idx]);
            generate(nums,idx+1,set);
            set.removeLast();
            generate(nums,idx+1,set);
        }
    }
}
