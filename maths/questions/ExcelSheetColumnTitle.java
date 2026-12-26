package questions;

public class ExcelSheetColumnTitle {

    class Solution {
        public String convertToTitle(int columnNumber) {
            char[] ch=new char[7];
            int i=ch.length;
            while(columnNumber!=0){
                columnNumber--;
                ch[--i]=(char)('A'+(columnNumber%26));
                columnNumber/=26;
            }

            return new String(ch,i,ch.length-i);
        }
    }
}
