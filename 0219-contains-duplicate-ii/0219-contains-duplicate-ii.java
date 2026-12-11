class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
     int n=nums.length;
    
     Set<Integer>lookup =new HashSet<>();

     for(int i=0,j=0;j<n;j++)
     {
        if(j-i >k)
        {
            lookup.remove(nums[i]);
         i++;
        }
        if(lookup.contains(nums[j]))
         return true;
     
    lookup.add(nums[j]);
     }
  
      return false;
    }
}