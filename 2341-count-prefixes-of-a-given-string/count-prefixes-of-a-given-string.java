class Solution {
    public int countPrefixes(String[] words, String s) {
        int n=s.length();
        int count=0;
        for(int i=0;i<words.length;i++){
            boolean flag=false;
            int j=0;
            if(words[i].length()>n){
                continue;
            }
            else{
                while(j<words[i].length()){
                    if(words[i].charAt(j)==s.charAt(j)){
                        j++;
                    }
                    else{
                        flag=true;
                        break;
                    }
                }
                if(!flag){
                    count++;
                }
            }
        }
        return count;
    }
}