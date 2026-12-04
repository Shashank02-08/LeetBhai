class Solution {
    public int firstMatchingIndex(String s) {
        int len = s.length() -1;
        int i =0;

        while (i<= len)
        {
            int last = len-i;
            if (s.charAt(i) == s.charAt(last))
            {
                return i;
            }
            i++;
        }
        return -1;
    }
}