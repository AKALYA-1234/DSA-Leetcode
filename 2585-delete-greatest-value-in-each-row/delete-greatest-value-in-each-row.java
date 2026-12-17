class Solution {
    public int deleteGreatestValue(int[][] grid) {
        int a=grid.length;
        int b=grid[0].length;
        for(int i=0;i<a;i++){
            Arrays.sort(grid[i]);
        }
        int ans=0;
        for(int i=b-1;i>=0;i--){
            int curr=Integer.MIN_VALUE;
            for(int j=0;j<a;j++){
                curr=Math.max(curr,grid[j][i]);
                System.out.print(curr+" ");
                if(j==a-1){
                    ans+=curr;
                }
            }
            System.out.println();
        }
        return ans;
    }
}