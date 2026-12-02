class Solution {
    public int climbStairs(int n) {

        if( n == 0 || n == 1)
        {
            return 1;
        }

        // return climbStairs(n-1)+climbStairs(n-2);
        int p1=1;
        int p2=1;
        for(int i=2;i<=n;i++)
        {
            int curr=p1+p2;
            p2=p1;
            p1=curr;
        }
        return p1;

    }
}