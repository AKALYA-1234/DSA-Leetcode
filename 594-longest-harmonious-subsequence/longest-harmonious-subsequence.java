class Solution {
    public int findLHS(int[] nums) {
        int ans=0;
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int n:nums){
            mp.put(n,mp.getOrDefault(n,0)+1);
        }
        for(int num:mp.keySet()){
            if(mp.containsKey(num+1)){
                ans=Math.max(ans,mp.get(num)+mp.get(num+1));
            }
        }
        return ans;
    }
}