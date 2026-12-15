class Solution {
    public int minSubArrayLen(int target, int[] nums) {
       int n=nums.length;
       int min=Integer.MAX_VALUE;
       int sum=0;
       for(int i=0,j=0;j<n;j++)
       {
           sum+=nums[j];
            while(sum >= target)
            {
              
                 min=Math.min(min,j-i+1);
                  sum-=nums[i];
                i++;
            }
       } 
    if(min>n)return 0;
         return min;
    }
}