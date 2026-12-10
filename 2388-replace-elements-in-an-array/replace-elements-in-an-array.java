class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<n;i++){
            mp.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int oldValue=operations[i][0];
            int newValue=operations[i][1];
            int index=mp.get(oldValue);
            nums[index]=newValue;
            mp.remove(oldValue);
            mp.put(newValue,index);
        }
        return nums;
    }
}