class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int count=0;

        int windowSum=0;
        for(int i=0;i<k;i++)
        {
            windowSum +=arr[i];
        }
        if((windowSum/k) >= threshold)
        {
            count++;
        }

        int avgSum=0;
        for(int i=k;i<arr.length;i++)
        {
            windowSum = windowSum - arr[i-k] + arr[i];
            avgSum = windowSum/k;
            if(avgSum >= threshold)
            {
                count++;
            }
        }
        return count;
        
    }
}