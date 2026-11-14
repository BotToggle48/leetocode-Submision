class Solution {
    TreeNode ans = null;
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        ans = null;
        if (p.val > q.val) {
            TreeNode temp = p;
            p = q;
            q = temp;
        }
        fun (root, p , q );
        return ans;
}
   private void fun (TreeNode root, TreeNode p, TreeNode q) {

   if (root == null) {
    return;
}
     if (root == p || root == q ) {
    ans = root;
    return;

}
    if (root.val < p.val) {
    fun (root.right, p, q);

}
   else if (root.val  > q.val) {
    fun(root.left, p, q);
}
  else {
    ans  = root;
    return;
}
}
}