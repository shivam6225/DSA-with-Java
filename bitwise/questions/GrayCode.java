package questions;

import java.util.*;

public class GrayCode {

    class Solution {
        public List<Integer> grayCode(int n) {
            List<Integer> list=new ArrayList<>();
            int length=1<<n;
            for(int i=0;i<length;i++){
                list.add(i^(i>>1));
            }

            return list;
        }
    }
}
