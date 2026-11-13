
class Solution {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return fun (root, 0, targetSum);

        
    }
    private boolean fun (TreeNode root, int sum, int target) {
        if (root == null) {
            return false;
        }
        sum = sum + root.val;
        if (root.left == null && root.right == null) {
            return sum == target;

        }
        boolean left = fun(root.left, sum, target);
        boolean right = fun (root.right, sum,target);
        return left || right;
    }
}