class Solution {
    public int maxProduct(int[] nums) {
        int minEnding = nums[0];
        int maxEnding = nums [0];
        int res = nums[0];
        //use loop 
        for (int i = 1; i < nums.length;i++) {
            int p1 = nums[i];
            int p2 = minEnding * nums[i];
            int p3 = maxEnding * nums[i];
            int newMax = Math.max (p1,Math.max(p2,p3));
            int newMin = Math.min (p1,Math.min(p2,p3));
            maxEnding = newMax;
            minEnding = newMin;
            res = Math.max (res, maxEnding);


        } 
        return res;
               
    }
    
}