class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer>map = new HashMap<>();
        int n= nums.length;
        for(int i=0;i<n;i++)
          map.put(nums[i],i);   
        
        for(int[] k:operations)
        {
            int index=map.get(k[0]);
           nums[index]=k[1];
           map.remove(k[0]);
           map.put(k[1],index);
           
        }
    return nums;
        
    }
}