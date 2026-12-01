class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        
        int sum=0;
        int l=0;
        int maxSubLength= Integer.MAX_VALUE;
        for(int h=0;h<nums.length;h++)
        {
            sum+=nums[h];

            while(sum >= target)
            {
                maxSubLength=Math.min(maxSubLength, h-l+1);
                sum -= nums[l];
                l++;
            }
            
        }
        return maxSubLength == Integer.MAX_VALUE? 0 : maxSubLength;
    }
}