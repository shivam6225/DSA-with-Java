package questions;

public class DecodedXORArray {

    class Solution {
        public int[] decode(int[] encoded, int first) {
            int n=encoded.length;
            int[] arr=new int[n+1];
            arr[0]=first;

            for(int i=0;i<n;i++){
                first^=encoded[i];
                arr[i+1]=first;
            }

            return arr;
        }
    }
}
