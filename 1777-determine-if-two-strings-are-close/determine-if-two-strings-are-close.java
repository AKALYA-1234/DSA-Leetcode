class Solution {
    public boolean closeStrings(String word1, String word2) {
        int a=word1.length();
        int b=word2.length();
        if(a!=b){
            return false;
        }
        HashMap<Character,Integer> mp=new HashMap<>();
        HashMap<Character,Integer> mp2=new HashMap<>();
        for(int i=0;i<a;i++){
            char curr=word1.charAt(i);
            mp.put(curr,mp.getOrDefault(curr,0)+1);
        }
        for(int i=0;i<b;i++){
            char curr=word2.charAt(i);
            mp2.put(curr,mp2.getOrDefault(curr,0)+1);
        }
        if(!mp.keySet().equals(mp2.keySet())){
            return false;
        }
        HashMap<Integer,Integer> m=new HashMap<>();
        HashMap<Integer,Integer> n=new HashMap<>();
        for(int num:mp.values()){
            m.put(num,m.getOrDefault(num,0)+1);
        }
        for(int num:mp2.values()){
            n.put(num,n.getOrDefault(num,0)+1);
        }
        if(m.equals(n)){
            return true;
        }
        else{
            return false;
        }
    }
}