class Solution {
    public boolean isPalindrome(String s) {
        int left=0;
        int right=s.length()-1;

        while(left < right)
        {
            if(!Character.isLetterOrDigit(s.charAt(left)))
            {
                left++;
            }
            else if(!Character.isLetterOrDigit(s.charAt(right)))
            {
                right--;
            }
            else
            {
                char c1 = Character.toLowerCase(s.charAt(left));
                char c2 = Character.toLowerCase(s.charAt(right));
                if(c1 != c2)
                {
                    return false;
                }
                left++;
                right--;
            }
        }
        return true;
    }
}