class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int ans=Integer.MIN_VALUE;
        int one=0,zero=0;
        int left=0;
        boolean flag=false;
        for(int right=0;right<n;right++){
            if(nums[right]==1){
                one++;
            }
            else{
                zero++;
                flag=true;
            }
            while(zero>1){
                if(nums[left]==0){
                    zero--;
                    left++;
                }
                else if(nums[left]==1){
                    one--;
                    left++;
                }
                else{
                    left++;
                }
            }
            ans=Math.max(ans,one);
        }
        if(!flag){
            return ans-1;
        }
        return ans;
    }
}