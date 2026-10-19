class Solution {
    public int singleNumber(int[] nums) {
        int bot = 0;
        for (int num:nums) {
            bot^= num;
        }
        return bot ;
    }
}



     