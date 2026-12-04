class Solution {
    public void moveZeroes(int[] nums) {
        int n=nums.length;
        int s=0;
        for(int f=0;f<n;f++)
        {
            if(nums[f] != 0)
            {
                nums[s]=nums[f];
                s++;
            }
        }
        while(s < n)
        {
            nums[s]=0;
            s++;
        }
        System.out.println(Arrays.toString(nums));
    }
}