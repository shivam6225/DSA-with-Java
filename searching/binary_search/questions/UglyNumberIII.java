package binary_search.questions;

public class UglyNumberIII {

    class Solution {
        long lab=0;
        long lac=0;
        long lbc=0;
        long labc=0;
        public int nthUglyNumber(int n, int a, int b, int c) {
            lab = lcm(a,b);
            lac = lcm(a,c);
            lbc = lcm(b,c);
            labc = lcm(lab,c);

            long low=0;
            long high=2_000_000_000;

            while(low<high){
                long mid = low + (high-low)/2;
                if(count(mid,a,b,c)>=n){
                    high=mid;
                }
                else {
                    low=mid+1;
                }
            }

            return (int)low;
        }

        public long count(long x,int a,int b,int c){
            return x/a+x/b+x/c-x/lab-x/lac-x/lbc+x/labc;
        }

        public long lcm(long x,long y){
            return (x/gcd(x,y))*y;
        }

        public long gcd(long x,long y){
            while(y!=0){
                long temp=y;
                y=x%y;
                x=temp;
            }
            return x;
        }
    }
}
