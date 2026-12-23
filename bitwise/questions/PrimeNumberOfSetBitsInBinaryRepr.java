package questions;

public class PrimeNumberOfSetBitsInBinaryRepr {

    class Solution {
        public int countPrimeSetBits(int left, int right) {
            int pcount=0;
            for(int i=left;i<=right;i++){
                int k=i;
                int count=0;
                while(k!=0){
                    count++;
                    k&=(k-1);
                }
                if(isPrime(count)){
                    pcount++;
                }
            }

            return pcount;
        }

        public boolean isPrime(int x){
            return x==2||x==3||x==5||x==7||x==11||x==13||x==17||x==19||x==23||x==29||x==31;
        }


    }
}
