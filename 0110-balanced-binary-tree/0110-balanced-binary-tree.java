
class Solution {
    public boolean isBalanced(TreeNode root) {
        return checkHeight(root) != -1;

    }
    private int checkHeight (TreeNode root ) {
        //base case
        if (root == null) {
            return 0;
        }
        int lh = checkHeight(root.left);
        if (lh == -1) {
            return -1;
        }
        // check right subtree
        int rh = checkHeight(root.right);
        if (rh == -1) {
            return -1;
        }

        if (Math.abs(lh - rh)> 1) {
            return -1;
        }
        return 1 + Math.max(lh,rh);


    
        
    }
}