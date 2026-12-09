class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int ans[]=new int[n];
        for(int[] k:bookings)
        {
            int left = k[0]-1,right=k[1]-1,seats=k[2];
            ans[left]+=seats;
            if(right+1<n)ans[right+1]-=seats;
            
        }
System.out.println(Arrays.toString(ans));
    for(int i=1;i<n;i++)
    {
      ans[i]+=ans[i-1];
    }
    return ans;
    }
}