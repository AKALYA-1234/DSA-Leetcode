class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int n=nums.length;
        if(k<=1){
            return 0;
        }
        int left=0;
        int ans=0;
        int prod=1;
        for(int right=0;right<n;right++){
            prod*=nums[right];
            while(prod>=k&&left<n){
                prod=prod/nums[left];
                left++;
            }
            ans+=right-left+1;
        }
        return ans;
    }
}