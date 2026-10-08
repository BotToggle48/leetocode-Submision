class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int count  = 0;
        int prefixSum = 0;
        int[] remainderCount = new int[k];
        remainderCount[0] = 1;

        for (int num: nums) {
            prefixSum += num;
            int rem = prefixSum %k;
            if (rem < 0 ) {
                rem += k;
            }
            count += remainderCount [rem];
            remainderCount[rem]++;
        }
       return count;
    }
}
