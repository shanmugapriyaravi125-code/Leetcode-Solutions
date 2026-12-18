class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int zeroes=0,max=0;
        for(int i=0,j=0;j<n;j++)
        {
            if(nums[j]==0)zeroes++;
            while(zeroes>1)
            {
                if(nums[i]==0)zeroes--;
            i++;
            }
            max=Math.max(max,j-i);
        }
    return max;
    }
}