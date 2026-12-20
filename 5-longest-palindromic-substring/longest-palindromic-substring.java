class Solution {
    boolean isPalindrome(String s){
        int n=s.length();
        int left=0;
        int right=n-1;
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public String longestPalindrome(String s) {
        int n=s.length();
        int maxlen=1,index=0;
        String maxsub="";
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                String sub=s.substring(i,j+1);
                if(isPalindrome(sub)&&sub.length()>maxlen){
                    maxsub=sub;
                    maxlen=sub.length();
                    index=i;
                }
            }
        }
        return s.substring(index,index+maxlen);
    }
}