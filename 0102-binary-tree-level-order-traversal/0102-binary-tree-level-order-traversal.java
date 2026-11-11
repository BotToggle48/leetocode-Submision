import java.util.*;
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        //edge case 
        if (root  == null) {
            return res;

        }
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            int lvlSize  = q.size();
            List<Integer> tmp = new ArrayList<>();
            while (lvlSize > 0 ) {
                TreeNode t = q.poll();
                tmp.add(t.val);
                if (t.left != null) {
                    q.offer(t.left);
                }
                if (t.right != null) {
                    q.offer(t.right);

                }
                lvlSize--;
            }
            res.add(tmp);
        }
        return res;

        
    }
}