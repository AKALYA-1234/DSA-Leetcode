class Solution {
    public List<Boolean> prefixesDivBy5(int[] nums) {
        int n=nums.length;
        List<Boolean> ans=new ArrayList<>();
        int rem=0;
        for(int i=0;i<n;i++){
            rem=(rem*2+nums[i])%5;
            if(rem==0){
                ans.add(true);
            }
            else{
                ans.add(false);
            }
        }
        return ans;
    }
}