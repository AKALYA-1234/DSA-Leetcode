class Solution {
    void dfs(char[][] grid,int row,int col){
        if(row<0||col<0||
           row>=grid.length||col>=grid[0].length||
           grid[row][col]=='0'){
            return;
        }
        grid[row][col]='0';
        dfs(grid,row-1,col);
        dfs(grid,row+1,col);
        dfs(grid,row,col-1);
        dfs(grid,row,col+1);
    }
    public int numIslands(char[][] grid) {
        int a=grid.length;
        int b=grid[0].length;
        int count=0;
        for(int i=0;i<a;i++){
            for(int j=0;j<b;j++){
                if(grid[i][j]=='1'){
                    count++;
                    dfs(grid,i,j);
                }
            }
        }
        return count;
    }
}