class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i = 0;i<9;i++){
            if(!row(board,i)) return false;
            if(!col(board,i)) return false;
            if(!subbox(board,3*(i/3),3* (i%3))) return false;
        }
        return true;
    }
    public boolean subbox(char[][] board, int r, int c){
        Set<Character> set = new HashSet<>();
        for(int i = r;i<r+3;i++){
            for(int j = c;j<c+3;j++){
                if(board[i][j] == '.') continue;
                if(set.contains(board[i][j])){
                    return false;
                }
                set.add(board[i][j]);
            }
        }
        return true;
    }
    public boolean col(char[][] board, int idx){
        Set<Character> set = new HashSet<>();
        for(int i = 0;i<9;i++){
            if(board[i][idx] == '.') continue;
            if(set.contains(board[i][idx])){
                return false;
            }
            set.add(board[i][idx]);
        }
        return true;
    }
    public boolean row(char[][] board, int idx){
        Set<Character> set = new HashSet<>();
        for(int i = 0;i<9;i++){
            if(board[idx][i] == '.') continue;
            if(set.contains(board[idx][i])){
                return false;
            }
            set.add(board[idx][i]);
        }
        return true;
    }
}
