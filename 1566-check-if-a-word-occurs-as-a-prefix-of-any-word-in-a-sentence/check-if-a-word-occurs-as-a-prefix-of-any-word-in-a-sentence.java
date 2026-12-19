class Solution {
    public int isPrefixOfWord(String sentence, String s) {
        int n=s.length();
        String[] words=sentence.trim().split("\\s+");
        for(int i=0;i<words.length;i++){
            if(words[i].startsWith(s)){
                return i+1;
            }
        }
        return -1;
    }
}