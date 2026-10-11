class Solution {
    public int characterReplacement(String s, int k) {
        int start = 0;
        int maxFreq = 0;
        int maxLength = 0;
        int [] freq = new int [26];
        for (int end = 0; end < s.length(); end++) {
            int index = s.charAt(end) -'A';
            freq[index]++;
            maxFreq = Math.max(maxFreq, freq[index]);
            while ((end - start + 1) - maxFreq > k) {
                int leftIndex = s.charAt(start) -'A';
                freq[leftIndex]--;
                start++;
            }
            maxLength = Math.max(maxLength , end - start +1);

        } 
        return maxLength;


         

        
    }
}