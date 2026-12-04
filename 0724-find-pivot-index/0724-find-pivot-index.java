class Solution {
    public int pivotIndex(int[] nums) {
        int n=nums.length;
     int prefix[]=new int[n+1];
     prefix[0]=0;
     for(int i=1;i<n+1;i++)
       prefix[i]=nums[i-1]+prefix[i-1];
    System.out.println(Arrays.toString(prefix));
    n=n+1;
    for(int i=1;i<n;i++)
    {
        if(prefix[i-1]==(prefix[n-1]-prefix[i]))
          return i-1;
    }
return -1;
    }
}