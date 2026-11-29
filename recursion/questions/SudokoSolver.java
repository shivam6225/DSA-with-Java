package questions;

public class SudokoSolver {

    class Solution {
        boolean[][] rows = new boolean[9][10];
        boolean[][] cols = new boolean[9][10];
        boolean[][] boxes = new boolean[9][10];
        public void solveSudoku(char[][] board) {
            for(int i=0;i<9;i++){
                for(int j=0;j<9;j++){
                    if(board[i][j]!='.'){
                        int num = board[i][j] - '0';
                        action(board,i,j,num);
                    }
                }
            }
            solve(board);
        }

        public boolean solve(char[][] board){
            int n = board.length;
            int row = -1;
            int col = -1;
            boolean emptyleft = true;
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if(board[i][j]=='.'){
                        row = i;
                        col = j;
                        emptyleft = false;
                        break;
                    }
                }
                if(emptyleft == false) {
                    break;
                }
            }

            if(emptyleft==true){
                return true;
            }

            for (int number = 1; number <= 9 ; number++) {
                if(!isSafe(board,row,col,number)){
                    board[row][col] = (char)(number+'0');
                    action(board,row,col,number);

                    if (solve(board)) {
                        return true;
                    }
                    else {
                        action(board,row,col,number);
                        board[row][col] = '.';
                    }
                }
            }

            return false;
        }

        public boolean isSafe(char[][] board,int row , int col , int num){
            int idx = (row/3)*3 + col/3;
            return  rows[row][num] || cols[col][num] || boxes[idx][num];
        }

        public void action(char[][] board,int row,int col,int number){
            int idx = (row/3)*3 + col/3;
            rows[row][number] = !rows[row][number];
            cols[col][number] = !cols[col][number];
            boxes[idx][number]= !boxes[idx][number];
        }


    }
}
