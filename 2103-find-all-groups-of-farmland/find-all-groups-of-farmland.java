class Solution {
    public int[][] findFarmland(int[][] land) {
        int a=land.length;
        int b=land[0].length;
        List<int[]> ans=new ArrayList<>();
        for(int i=0;i<a;i++){
            for(int j=0;j<b;j++){
                if(land[i][j]==1){
                    int start_row=i;
                    int start_col=j;
                    int end_row=i;
                    int end_col=j;
                    while(end_col+1<b && land[start_row][end_col+1]==1){
                        end_col++;
                    }
                    while(end_row+1<a && land[end_row+1][start_col]==1){
                        end_row++;
                    }
                    ans.add(new int[]{start_row,start_col,end_row,end_col});
                    for(int p=start_row;p<=end_row;p++){
                        for(int q=start_col;q<=end_col;q++){
                            land[p][q]=0;
                        }
                    }
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}