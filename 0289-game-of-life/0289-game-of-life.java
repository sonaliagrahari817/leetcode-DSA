class Solution {
    public void gameOfLife(int[][] board) {
        int m=board.length;
        int n=board[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                int live =0;
                for(int x=-1;x<=1;x++){
                    for(int y=-1;y<=1;y++){
                        if(x==0 && y==0){
                            continue;
                        }
                        int ni=i+x;
                        int nj=j+y;
                        if(ni>=0 && ni<m && nj>=0 && nj<n){
                            if(board[ni][nj]==1 || board[ni][nj]==2){
                                live++;
                            }
                        }
                    }
                }
                if(board[i][j]==1){
                    if(live<2||live>3){
                        board[i][j]=2;
                    }
                }
                else{
                    if(live==3){
                        board[i][j]=3;
                    }
                }
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]==2){
                    board[i][j]=0;
                }
                else if(board[i][j]==3){
                    board[i][j]=1;
                }
            }
        }
    }

}