class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int freq[] = new int[26];
        for(char c:word.toCharArray()){
           freq[c-'a']++;
        }
        int sum=0;
        for(int i=0;i<limits.length;i++){
            sum+=Math.min(freq[chars.charAt(i)-'a'],limits[i]);
        }return sum;
    }
}