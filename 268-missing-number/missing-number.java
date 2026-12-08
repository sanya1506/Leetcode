class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int expSum = n*(n+1)/2;
        int actualSum =0;
        for(int i= 0; i<nums.length; i++){
            actualSum += nums[i];
        }
        int ans = expSum - actualSum;
        return ans;
    }
}