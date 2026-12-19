class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<words.length;i++){
            sb.append(words[i]);
            if(sb.length()==n){
                return sb.toString().equals(s);
            }
            else if(sb.length()>n){
                return false;
            }
        }
        return false;
    }
}