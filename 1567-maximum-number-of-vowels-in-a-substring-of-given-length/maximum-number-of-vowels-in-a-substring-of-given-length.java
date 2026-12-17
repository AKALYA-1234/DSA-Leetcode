class Solution {
    public boolean isVowel(char ch){
        return ch=='a'||ch=='A'||ch=='e'||ch=='E'||ch=='i'||ch=='I'||ch=='o'||ch=='O'||ch=='u'||ch=='U';
    }
    public int maxVowels(String s, int k) {
        int n=s.length();
        int count=0;
        int ans=Integer.MIN_VALUE;
        for(int i=0;i<k;i++){
            if(isVowel(s.charAt(i))){
                count++;
            }
        }
        ans=Math.max(ans,count);
        int prev=0;
        for(int i=k;i<n;i++){
            char curr=s.charAt(i);
            if(isVowel(curr)){
                count++;
            }
            if(isVowel(s.charAt(prev))){
                count--;
            }
            prev++;
            ans=Math.max(ans,count);
        }
        return ans;
    }
}