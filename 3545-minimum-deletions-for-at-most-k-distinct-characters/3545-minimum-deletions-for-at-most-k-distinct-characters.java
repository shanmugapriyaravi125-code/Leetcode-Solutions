class Solution {
    public int minDeletion(String s, int k) {
      
        int alpha[]=new int[26];
        for(char c:s.toCharArray())
        {
           alpha[c-'a']++;
        }
Arrays.sort(alpha);

int c=0;
        for(int i=25-k;i>=0;i--)
        { 
            if(alpha[i]==0)return c;
        c+=alpha[i];
        }
    return 0;
    }
}