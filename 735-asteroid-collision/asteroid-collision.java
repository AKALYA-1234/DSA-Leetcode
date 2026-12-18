class Solution {
    public int[] asteroidCollision(int[] nums) {
        int n=nums.length;
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++){
            int curr=nums[i];
            boolean alive=true;
            while(alive&&curr<0&&!st.isEmpty()&&st.peek()>0){
                if(st.peek()<-curr){
                    st.pop();
                }
                else if(st.peek()==-curr){
                    st.pop();
                    alive=false;
                }
                else{
                    alive=false;
                }
            }
            if(alive){
                st.push(curr);
            }
        }
        int[] arr=new int[st.size()];
        int k=st.size()-1;
        while(!st.isEmpty()){
            arr[k--]=st.pop();
        }
        return arr;
    }
}