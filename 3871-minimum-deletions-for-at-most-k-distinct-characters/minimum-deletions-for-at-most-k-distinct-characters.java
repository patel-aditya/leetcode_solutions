class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;
        for(char c: s.toCharArray()){
            if(freq[c-'a'] == 0) distinct++;
            freq[c-'a']++;
        }

        Arrays.sort(freq);

        int count = 0;
        for(int i = 0; i < 26; i++){
            if(distinct <= k) return count;
            if(freq[i] != 0){
                distinct--;
                count += freq[i];
            }
        }
        return count;
    }
}