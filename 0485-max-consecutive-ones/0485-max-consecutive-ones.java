class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int ans = 0;
        for (int n: nums ) {
            if (n == 0){
                count = 0;
            }
            else {
                count = count + 1 ;//count++

            }
            if (count > ans ){
                ans = count;

            }

            }
            return ans;

        }


        
    }
