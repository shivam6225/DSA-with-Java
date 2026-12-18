package questions;

public class WordSearch {

    class Solution {
        int m;
        int n;
        char[][] board ;
        public boolean exist(char[][] board, String word) {
            m =board.length;
            n =board[0].length;
            this.board = board;
            int[] freq = new int[128];

            if(m*n < word.length()){
                return false;
            }

            for(int i=0;i<word.length();i++){
                freq[word.charAt(i)]++;
            }

            for(char[] row:board){
                for(char val:row){
                    freq[val]--;
                }
            }

            for(int fre:freq){
                if(fre>0){
                    return false;
                }
            }


            //find row and col of start of word
            //if multiple that means word can start from multiple
            for(int i=0;i<m;i++){
                for(int j=0;j<n;j++){
                    if(board[i][j]==word.charAt(0)){
                        if(dfs(i,j,0,word)){
                            return true;
                        }
                    }
                }
            }

            return false;
        }

        public boolean dfs(int row,int col,int index,String word){
            if(index==word.length()){
                return true;
            }

            if(row>=m || col>=n || row<0 || col<0 || board[row][col]!=word.charAt(index)){
                return false;
            }

            board[row][col]='#';

            boolean valid = dfs(row+1,col,index+1,word)||dfs(row-1,col,index+1,word)||dfs(row,col+1,index+1,word)||dfs(row,col-1,index+1,word);

            board[row][col]=word.charAt(index);

            return valid;
        }


    }
}
