class Solution {
    public boolean isValidSudoku(char[][] board) {
        //check row
        for(int i=0;i<9;i++){
            boolean[] seen = new boolean[10];

            for(int j=0;j<9;j++){
                int num = board[i][j]-'0';
                if(board[i][j]=='.'){
                    continue;
                }
                if(seen[num]==true){
                    return false;
                }
                seen[num]=true;
            }
        }
        //check columns

        for(int j=0;j<9;j++){
            boolean[] seen = new boolean[10];

            for(int i=0;i<9;i++){
                int num = board[i][j]-'0';
                if(board[i][j]=='.'){
                    continue;
                }
                if(seen[num]==true){
                    return false;
                }
                seen[num]=true;
            }
        }
        //check 3x3
        for(int boxRow=0;boxRow<9;boxRow+=3){
            for(int boxCol=0;boxCol<9;boxCol+=3){
                boolean[] seen = new boolean[10];
            
                for(int i=0;i<3;i++){
                    for(int j=0;j<3;j++){
                        int num = board[boxRow+i][boxCol+j]-'0';
                        if(board[boxRow+i][boxCol+j]=='.'){
                            continue;
                        }
                        if(seen[num]==true){
                            return false;
                        }
                        seen[num]=true;
                    }
                }
            }
        }
        return true;  
    }
}