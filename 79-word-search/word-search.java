class Solution {
    private boolean dfs(int row,int col,int wordIndex,char[][] board,String word){
        if(wordIndex == word.length()){
            return true;

        }

        int rows = board.length;
        int cols = board[0].length;

        if(row<0 || row>=rows || col<0 || col>=cols){
            return false;
        }

        if(board[row][col] != word.charAt(wordIndex)){
            return false;
        }

        char saved = board[row][col];
        board[row][col] = '#';

        boolean found = dfs(row+1,col,wordIndex+1,board,word) ||
                        dfs(row-1,col,wordIndex+1,board,word) ||
                        dfs(row,col+1,wordIndex+1,board,word) ||
                        dfs(row,col-1,wordIndex+1,board,word);


        board[row][col] = saved;

        return found;
    }
    public boolean exist(char[][] board, String word) {
        
        int rows = board.length;
        int cols = board[0].length;

        for(int i=0;i<rows;i++){
            for(int j =0;j<cols;j++){

                if(dfs(i,j,0,board,word)){
                    return true;
                }
            }
        }
        return false;
    }
}