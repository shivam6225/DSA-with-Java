package questions;

import java.util.*;

public class NQueens {
    class Solution {
        char[][] board;
        List<List<String>> list;
        public List<List<String>> solveNQueens(int n) {
            board = new char[n][n];
            for(char[] arr:board){
                Arrays.fill(arr,'.');
            }

            list= new ArrayList<>();

            placeQueens(0);
            return list;
        }

        public void placeQueens(int row){
            if(row==board.length){
                List<String> listBoard = new ArrayList<>();
                for(char[] arr:board){
                    listBoard.add(new String(arr));
                }
                list.add(listBoard);
                return;
            }

            for(int col=0;col<board.length;col++){
                if(isSafe(row,col)){
                    board[row][col]='Q';
                    placeQueens(row+1);
                    board[row][col]='.';
                }
            }
        }

        public boolean isSafe(int row,int col){
            for(int i=0;i<row;i++){
                if(board[i][col]=='Q'){
                    return false;
                }
            }

            int maxLeft = Math.min(row,col);
            for(int i=0;i<=maxLeft;i++){
                if(board[row-i][col-i]=='Q'){
                    return false;
                }
            }

            int maxRight = Math.min(row,board.length-col-1);
            for(int i=0;i<=maxRight;i++){
                if(board[row-i][col+i]=='Q'){
                    return false;
                }
            }

            return true;
        }
    }
}
