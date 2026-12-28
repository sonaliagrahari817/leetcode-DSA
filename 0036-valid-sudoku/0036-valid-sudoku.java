class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set <Character>[] rows=new HashSet[9];
        Set <Character>[] cols=new HashSet[9];
        Set <Character>[] boxes=new HashSet[9];
        for(int i=0;i<9;i++){
            rows[i]=new HashSet<>();
            cols[i]=new HashSet<>();
            boxes[i]=new HashSet<>(); 
        }
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                char nums=board[i][j];
                if(nums=='.'){
                    continue;
                }
                int boxIndex=(i/3)*3+(j/3);
                if(!rows[i].add(nums)){
                    return false;
                }
                if(!cols[j].add(nums)){
                    return false;
                }
                if(!boxes[boxIndex].add(nums)){
                    return false;
                }
            }
        }
        return true;
    }
}