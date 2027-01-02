class Solution {
    public int secondHighest(String s) {
     int n= s.length();
     int fmax=-1,smax=-1;
     for(char c:s.toCharArray())
     {
        int ch= c-'0';
       // System.out.println(ch);
        if(ch>=0 && ch<=9)
        {
            if(ch>fmax)
            {
             smax=fmax;
             fmax=ch;
            }
            if(ch<fmax && ch>smax)
             smax=ch;
        }

     }
    //  int smax=-1;
    //  for(char c:s.toCharArray())
    //  {
    //       if(c-'0'>=0 && c-'0'<=9)
    //     {
    //         if(c-'0'<fmax && c-'0'>smax)
    //          smax=c-'0';
    //     }
    //  }
  return smax;

    }
}