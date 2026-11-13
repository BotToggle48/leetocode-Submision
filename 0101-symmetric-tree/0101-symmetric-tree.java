
class Solution {
    public boolean isSymmetric(TreeNode root) {
        return fun (root.left, root.right);
    }
    private boolean fun (TreeNode n1,TreeNode n2) {
        if (n1 == null && n2 == null) {
             return true;

       }
          if (n1 == null || n2 == null) {
             return false;

        }
        if (n1.val != n2.val ) {
            return false;

        }
        boolean r1 = fun (n1.left , n2.right);
        boolean r2 = fun (n1.right , n2.left);
        return r1 && r2;


}
}
