class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int start = 0;
        int end = 0;
        int Sum = 0;
        int minLength = Integer.MAX_VALUE;
        while (end < nums.length) {
            Sum = Sum + nums[end];
            while (Sum >= target){
                int currentLength = end - start+1;
                minLength = Math.min (minLength, currentLength);
                Sum = Sum -nums[start];
                start++;
            }
                end++; 
            }
            if (minLength == Integer.MAX_VALUE) {
                return 0;

            }
            return minLength;
        
        
    }
}