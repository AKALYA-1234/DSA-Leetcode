class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] prefixsum=new long[n];
        prefixsum[0]=nums[0];
        for(int i=1;i<n;i++){
            prefixsum[i]=prefixsum[i-1]+nums[i];
        }
        long min=Integer.MAX_VALUE;
        int ans=0;
        for(int i=0;i<n;i++){
            long left=prefixsum[i]/(i+1);
            long right=0;
            if(i!=n-1){
                right=(prefixsum[n-1]-prefixsum[i])/(n-i-1);
            }
            long curr=Math.abs(left-right);
            if(curr<min){
                min=curr;
                ans=i;
            }
        }
        return ans;
    }
}