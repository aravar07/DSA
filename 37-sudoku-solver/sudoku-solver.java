class Solution {
    public void solveSudoku(char[][] board) {
        solve(board);
    }
    public boolean solve(char[][] board){
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]=='.'){
                    for(int num=1;num<=9;num++){
                        char ch = (char)(num+'0');
                        if(isValid(board,i,j,ch)){
                            board[i][j]=ch;
                            if(solve(board)){
                                return true;
                            }
                            board[i][j]='.';    
                        }
                        
                    }
                    return false;

                }
            }
        }
        return true;
    }
    public boolean isValid(char[][] board, int row, int col, char num){
        for(int j=0;j<9;j++){
            if(board[row][j]==num){
                return false;
            }
        }
        for(int i=0;i<9;i++){
            if(board[i][col]==num){
                return false;
            }
        }
        int boxRow = (row/3)*3;
        int boxCol = (col/3)*3;

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(board[boxRow+i][boxCol+j]==num){
                    return false;
                }
            }
        }
        return true;
    }
}