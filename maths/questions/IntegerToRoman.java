package questions;

public class IntegerToRoman {

    class Solution {
        static int[] values=new int[]{
                1000,
                900,
                500,
                400,
                100,
                90,
                50,
                40,
                10,
                9,
                5,
                4,
                1
        };

        static String[] sym=new String[]{
                "M",
                "CM",
                "D",
                "CD",
                "C",
                "XC",
                "L",
                "XL",
                "X",
                "IX",
                "V",
                "IV",
                "I"
        };

        public String intToRoman(int num) {
            StringBuilder sb = new StringBuilder();

            for(int i=0;i<values.length && num>0;i++){
                while(values[i]<=num){
                    sb.append(sym[i]);
                    num-=values[i];
                }
            }

            return sb.toString();
        }
    }
}
