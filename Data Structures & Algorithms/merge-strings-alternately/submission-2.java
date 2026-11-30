class Solution {
    public String mergeAlternately(String word1, String word2) {
        
        StringBuilder newWord = new StringBuilder();

        char[] word1arr = word1.toCharArray();
        char[] word2arr = word2.toCharArray();

        int m = word1arr.length;
        int n = word2arr.length;

        for(int i = 0; i<m || i < n; i++){
            if(i<m){
                newWord.append(word1arr[i]);
            }
            if(i<n){
                newWord.append(word2arr[i]);
            }   
        }
        return newWord.toString();
    }
}