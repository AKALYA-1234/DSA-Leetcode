class Solution {
    public String mergeAlternately(String word1, String word2) {
        int a=word1.length();
        int b=word2.length();
        int i=0;
        int j=0;
        StringBuilder s=new StringBuilder();
        while(a!=0&&b!=0){
            s.append(word1.charAt(i++));
            a--;
            s.append(word2.charAt(j++));
            b--;
        }
        while(a!=0){
            s.append(word1.charAt(i++));
            a--;
        }
        while(b!=0){
            s.append(word2.charAt(j++));
            b--;
        }
        return new String(s);
    }
}