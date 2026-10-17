class Solution {
    public int findGCD(int[] nums) {
        int min = nums[0];
        int max  = nums[0];
        //find max and min
        for (int num : nums){
            if (num < min){
                min = num;
            }
            if (num > max){
                max = num;
            }
        }
        int a  = max;
        int b= min;
        while (max % min != 0){
            int remainder = max % min;
           max = min;
            min = remainder;
        }
        return min;   
    }
}