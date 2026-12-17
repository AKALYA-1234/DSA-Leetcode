class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length;
        int left=0;
        int zero=0;
        int ans=Integer.MIN_VALUE;
        for(int right=0;right<n;right++){
            if(nums[right]==0){
                zero++;
            }
            while(zero>k){
                if(nums[left]==0){
                    zero--;
                    left++;
                }
                else{
                    left++;
                }
            }
            ans=Math.max(ans,right-left+1);
        }
        return ans;
    }
}