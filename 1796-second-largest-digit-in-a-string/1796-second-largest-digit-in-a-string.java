class Solution {
    public int secondHighest(String s) {
     int n= s.length();
     int fmax=0;
     for(char c:s.toCharArray())
     {
        if(c-'0'>=0 && c-'0'<=9)
        {
            if(c-'0'>fmax)
             fmax=c-'0';
        }
     }
     int smax=-1;
     for(char c:s.toCharArray())
     {
          if(c-'0'>=0 && c-'0'<=9)
        {
            if(c-'0'<fmax && c-'0'>smax)
             smax=c-'0';
        }
     }
  return smax;

    }
}