class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length())
        {
            return false;
        }
        HashMap<Character,Integer> freq=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            char chs=s.charAt(i);
            char cht=t.charAt(i);

            freq.put(chs,freq.getOrDefault(chs,0)+1);
            freq.put(cht,freq.getOrDefault(cht,0)-1);
        }
        for(int count : freq.values())
        {
            if(count != 0)
            {
                return false;
            }
        }
        return true;
    }
}