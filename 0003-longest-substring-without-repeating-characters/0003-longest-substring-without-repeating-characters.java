import java.util.*;
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int start = 0;
        int end = 0;
        int maxLength = 0;
        List <Character> list = new ArrayList<>();
        while (end < s.length()) {
            while (list.contains (s.charAt(end))) {
                list.remove(Character.valueOf(s.charAt(start)));
                start++;
            }
        list.add(s.charAt(end));
        maxLength = Math.max(maxLength, end - start + 1);
        end++;
        
    }
    return maxLength;

}
}