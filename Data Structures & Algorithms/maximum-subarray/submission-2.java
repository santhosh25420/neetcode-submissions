class Solution {
    public int maxSubArray(int[] nums) {
        int currSum =nums[0];
        int maxSum = nums[0];
        for(int i=1;i<nums.length;i++){
            int tempSum = currSum+nums[i];
            currSum = (tempSum>nums[i])?tempSum:nums[i];
            maxSum = (currSum>maxSum)?currSum:maxSum;
        }
        return maxSum;
    }
}
