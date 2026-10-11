class Solution {
    public int maxVowels(String s, int k) {
        int start = 0;
        int end = 0;
        int count = 0;
        int maxVowels = 0;
        while (end < s.length()) {
            char ch = s.charAt(end);
            if (ch == 'a'|| ch == 'e' || ch =='i'|| ch == 'o'|| ch == 'u' ) {
                count++;
            }
            if (end - start +1 == k) {
                maxVowels = Math.max (maxVowels , count );
                char outgoing = s.charAt(start);
                if (outgoing == 'a'|| outgoing == 'e'|| outgoing == 'i' || outgoing == 'o'|| outgoing == 'u'){
                    count--;
                }
                start++;

            }
            end++;


            }
            return maxVowels;

        


        
    }
}