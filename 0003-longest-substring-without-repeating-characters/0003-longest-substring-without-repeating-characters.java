class Solution {
    public int lengthOfLongestSubstring(String s) {
       char c[]=s.toCharArray();
       Map<Character,Integer> map = new HashMap<>();
       int n=c.length;
       if(n==1)return 1;
       int max=0;
      for(int i=0,j=0;j<n;j++)
      {
          map.merge(c[j],1,Integer::sum);
          while(map.get(c[j])!=1)
          {
            map.put(c[i],map.getOrDefault(c[i],0)-1);
            i++;
          }
        max=Math.max(max,j-i+1);
      }
    return max;


    }
}