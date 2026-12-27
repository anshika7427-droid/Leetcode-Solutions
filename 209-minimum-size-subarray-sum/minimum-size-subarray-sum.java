class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        // int res = Integer.MAX_VALUE;
        // int n = nums.length;

        // for(int i = 0 ; i < n ; i++){
        //     int currSum = 0;
        //     int j = i;
        //     while(j < n){
        //         currSum += nums[j];

        //         if(currSum >= target){
        //             res = Math.min(res , j - i + 1);
        //             break;
        //         }
        //         j++;
        //     }
        // }
        // return res == Integer.MAX_VALUE ? 0 : res;

        int l = 0;
        int res = Integer.MAX_VALUE;
        int total = 0;
        int n = nums.length;

        for(int i = 0 ; i < n ; i++){
            total += nums[i];
            while(total >= target){
                res = Math.min(res , i - l + 1);
                total -= nums[l];
                l++;
            }
        }
        return res == Integer.MAX_VALUE ? 0 : res;
    }
}