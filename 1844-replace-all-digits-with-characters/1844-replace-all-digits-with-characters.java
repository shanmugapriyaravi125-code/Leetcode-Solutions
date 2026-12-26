class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuffer ans=new StringBuffer();
        for(int i=0;i<n;i++)
        {
            if(i%2==0)
                ans.append(s.charAt(i));
            else
            {
                ans.append(
                    Character.valueOf(
                        (char)
                        (s.charAt(i) - '0' +  ans.charAt(ans.length()-1))
                    )
                );
            }
                // ans.append(Character.valueOf((s.charAt(i)+(ans.charAt(ans.length()-1)-'0'))));
        }
    return ans.toString();
    }
}