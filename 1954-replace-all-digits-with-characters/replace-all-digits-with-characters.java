class Solution {
    public String replaceDigits(String s) {
        int len = s.length();
        StringBuilder ans = new StringBuilder();        

        for (int i = 1 ; i < len ; i+=2)
        {
            ans.append(s.charAt(i-1));
            int digit = (int) s.charAt(i-1) + s.charAt(i) - '0';
            ans.append((char)digit);
        }
        if (len % 2 != 0) 
        {
            ans.append(s.charAt(len-1));
        }
        return ans.toString();
    }
}