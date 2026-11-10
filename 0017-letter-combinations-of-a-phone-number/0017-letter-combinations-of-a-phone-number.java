import java.util.*;
class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits.length() == 0) {
            return res;

        }
        String[] f = {"","","abc", "def","ghi","jkl", "mno", "pqrs", "tuv", "wxyz"};
        StringBuilder diary = new StringBuilder();
        fun (digits, 0, diary,res, f);
        return res;
    }
    void fun (String s, int idx,StringBuilder diary, List <String> res, String[] f) {
        if (idx == s.length()) {
            res.add(diary.toString());
            return;
        }
        String choice = f[s.charAt(idx)-'0'];
        for (int j = 0; j < choice.length(); j++) {
            diary.append(choice.charAt(j));
            fun(s, idx +1, diary,res, f);
            diary.deleteCharAt(diary.length()-1);
        
        }
    }
}