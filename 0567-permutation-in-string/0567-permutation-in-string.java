class Solution {
    public boolean checkInclusion(String s1, String s2) {
      int arr1[]=new int[26];
      for(char c:s1.toCharArray())
       arr1[c-'a']++;
       //System.out.println(Arrays.toString(arr1));
      int n=s2.length();
      int m=s1.length(); 
      if(m>n)return false;
      int arr2[]=new int[26];
      for(int i=0,j=0;j<n;j++)
      {
        arr2[s2.charAt(j)-'a']++;
         if(j-i+1==m )
         {
            if(Arrays.equals(arr1,arr2))
            return true;
            else
             {
                
                arr2[s2.charAt(i)-'a']--;
                i++;
                 

             } 
      }        
      }
return false;

    }
}