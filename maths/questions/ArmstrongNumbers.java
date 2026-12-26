package questions;

public class ArmstrongNumbers {

    class Solution {
        public boolean armstrongNumber(int n) {
            // code here
            int digits=0;
            int temp=n;

            while(temp!=0){
                digits++;
                temp/=10;
            }

            int sum=0;

            temp=n;

            while(temp!=0){
                int k=temp%10;
                sum+=Math.pow(k,digits);
                temp/=10;
            }

            return sum==n;
        }
    }
}
