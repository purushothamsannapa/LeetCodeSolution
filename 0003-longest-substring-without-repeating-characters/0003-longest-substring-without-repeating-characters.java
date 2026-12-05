class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> map=new HashSet<>();
        int left=0;
        int ans=0;
        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            while(map.contains(ch))
            {
                
                map.remove(s.charAt(left));
                left++;
            }
           map.add(ch);
           ans=Math.max(ans,i - left +1);

        }
        return ans;
    }
}