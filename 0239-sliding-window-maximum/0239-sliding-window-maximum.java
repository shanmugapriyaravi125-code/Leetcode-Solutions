class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n=nums.length;
        int max=0;
        int ans[]=new int[n-k+1];
        List<Integer> l = new ArrayList<>();
        int p=0;
        if(k==1)return nums; 
        for(int i=0,j=0;j<n;j++)
        {
                while(!l.isEmpty()&& nums[j] > nums[l.getLast()]){
               l.removeLast();}
                l.add(j);
              if(j-i+1 ==k)
              {
               ans[p++]=nums[l.get(0)];
               if(nums[l.getFirst()]==nums[i])
                l.removeFirst();
               i++;
              }
          
       
        }
return ans;
    }
}