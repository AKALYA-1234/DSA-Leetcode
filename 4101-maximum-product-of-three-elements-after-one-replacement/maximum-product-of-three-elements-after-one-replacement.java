class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        long max=Integer.MIN_VALUE;
        long max2=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            long curr=Math.abs((long)nums[i]);
            if(curr>=max){
                max2=max;
                max=curr;
            }
            else if(curr>max2 &&curr<max){
                max2=curr;
            }
        }
        return 100000L*max*max2;
    }
}