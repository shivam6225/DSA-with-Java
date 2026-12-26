package questions;

import java.util.*;

public class SelfDividingNumbers {
    class Solution {
        public List<Integer> selfDividingNumbers(int left, int right) {
            List<Integer> list=new ArrayList<>();

            for(int i=left;i<=right;i++){
                if(isDividing(i)){
                    list.add(i);
                }
            }

            return list;
        }

        public boolean isDividing(int num){
            int temp=num;
            while(temp!=0){
                int k=temp%10;
                if(k==0 || num%k!=0){
                    return false;
                }
                temp/=10;
            }

            return true;
        }
    }
}
