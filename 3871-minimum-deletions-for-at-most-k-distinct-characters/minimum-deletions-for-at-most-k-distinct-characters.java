class Solution {
    public int minDeletion(String s, int k) {
       int n=s.length();
       HashMap<Character,Integer> mp=new HashMap<>();
       for(int i=0;i<n;i++){
        mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
       } 
       if(mp.size()<=k){
        return 0;
       }
       int ans=0;
       char minkey='a';
       while(mp.size()>k){
        int min=Integer.MAX_VALUE;
        for(char key:mp.keySet()){
            if(mp.get(key)<min){
                min=mp.get(key);
                minkey=key;
            }
        }
        ans+=min;
        mp.remove(minkey);
       }
       return ans;
    }
}