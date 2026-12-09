class Solution {
    public boolean isVowel(char ch){
        return ch=='a'||ch=='A'||ch=='e'||ch=='E'||ch=='i'||
               ch=='I'||ch=='o'||ch=='O'||ch=='u'||ch=='U';
    }
    public String reverseVowels(String s) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            if(isVowel(s.charAt(i))){
                sb.append(s.charAt(i));
            }
        }
        int k=0;
        int len=sb.length()-1;
        char[] str2=new char[n];
        for(int i=0;i<n;i++){
            if(isVowel(s.charAt(i))){
                str2[i]=sb.charAt(len--);
            }
            else{
                str2[i]=s.charAt(i);
            }
        }
        return new String(str2);
    }
}