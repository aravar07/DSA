class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        
        boolean[][] visited = new boolean[m][n];

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]==word.charAt(0)){
                    if(dfs(board,word,i,j,0,visited,m,n)){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public boolean dfs(char[][]board, String word, int i, int j, int index, boolean[][] visited, int m, int n){
        if(i<0||j<0||i>=m||j>=n||visited[i][j]){
            return false;
        }
        if(board[i][j]!=word.charAt(index)){
            return false;
        }
        if(index==word.length()-1){
            return true;
        }
        visited[i][j]=true;

        boolean found = dfs(board,word,i-1,j,index+1,visited,m,n)||dfs(board,word,i+1,j,index+1,visited,m,n)||dfs(board,word,i,j-1,index+1,visited,m,n)||dfs(board,word,i,j+1,index+1,visited,m,n);

        visited[i][j]=false;

        return found;
       
    }
}