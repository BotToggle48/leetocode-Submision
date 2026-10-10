class Solution {
    public double findMaxAverage(int[] nums, int k) {
        
        int n = nums.length;
        int Sum = 0;
        for (int i = 0 ; i< k; i++) {
            Sum+= nums [i];
        }
        int maxSum = Sum;
        for (int i = k; i< n; i++) {
            Sum = Sum - nums[i-k] + nums[i];
            if (Sum > maxSum) {
                maxSum = Sum;

            }
        }
        return (double) maxSum /k;
        

        

        
        
    }
} 