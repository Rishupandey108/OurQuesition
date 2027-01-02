class Solution {
    public int secondHighest(String s) {
       int max =-1,smax =-1;

       for(int i=0;i<s.length();i++)
       {
        if(Character.isDigit(s.charAt(i)))
        {
            int digit = s.charAt(i) -'0';
            if(digit> max)
            {
                smax = max;
                max = digit;
            } else if(digit>smax&& max!=digit)
            {
                smax =digit;
            }
        }
       }
       return smax; 
    }
}