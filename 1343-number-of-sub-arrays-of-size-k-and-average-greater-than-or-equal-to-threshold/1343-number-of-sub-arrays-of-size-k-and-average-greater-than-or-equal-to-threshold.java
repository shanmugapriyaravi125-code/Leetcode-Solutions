class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n=arr.length;
    
        int sum =0;
        int count =0;
        for(int i=0,j=0;j<n;j++)
        {
            sum+=arr[j];
            if(j-i+1 == k)
            {
                int avg=sum/k;
                System.out.println(avg);   
                if(avg >= threshold)
                 count++;
                sum-=arr[i];
                  i++;
            }

        }
    return count;
        
    }
}