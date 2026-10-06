class Solution {
    public int subarraySum(int[] nums, int k) {
        int count  = 0;
        for (int  i = 0; i < nums.length;i++) {
            int Sum = 0;
            for (int j = i; j< nums .length;j++) {
                Sum = Sum + nums[j];
                if (Sum==k) {
                    count++;
                }
            }
        }
        return count;
            }
        }





        
   