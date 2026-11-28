class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int maxSum=0;
        for(int i=0;i<k;i++)
        {
            maxSum += nums[i];
        }
        int mean = maxSum;

        for(int i=k;i<nums.length;i++)
        {
            maxSum = maxSum - nums[i-k] + nums[i];
            mean=Math.max(maxSum,mean);
            
        }
        return (double) mean/k;
        
    }
}