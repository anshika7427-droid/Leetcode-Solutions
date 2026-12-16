class Solution {
    public boolean isCircularSentence(String sentence) {
        String[] words = sentence.split(" ");
        if(words.length == 0) return false;
        if(words.length == 1){
            if(words[0].charAt(0) == words[0].charAt(words[0].length() - 1)){
                return true;
            }else{
                return false;
            }
        }
        for(int i = 0 ; i < words.length ; i++){
            int n = words[i].length();
            if(words[i].charAt(n-1) != words[(i+1) % words.length].charAt(0)){
                return false;
            }
        }
        return true;
    }
}