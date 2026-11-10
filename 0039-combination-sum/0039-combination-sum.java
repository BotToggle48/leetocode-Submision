import java.util.*;
class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List <Integer> diary = new ArrayList<>();
        fun(candidates, candidates.length, 0, diary, 0, res, target);
        return res;
    }
    void fun (int[] a, int n, int idx,
    List <Integer> diary, int sum,
    List <List<Integer>> res, int tar) {
        if (idx == n) {
            if (sum == tar) {
                res.add(new ArrayList<>(diary));
            }
            return;
        }
        fun (a,n, idx+1, diary,sum,res,tar);
        if (sum + a[idx] <= tar) {
            diary.add(a[idx]);
            fun (a, n , idx , diary, sum + a[idx], res, tar);
            diary.remove(diary.size() - 1);
        }
    }
         



        
    
}