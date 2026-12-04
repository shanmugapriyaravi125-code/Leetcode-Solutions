class NumArray {
   int arr[];
    public NumArray(int[] nums) {
        arr= nums;
    }
    
    public int sumRange(int left, int right) {
        int n= arr.length,sum=0;
        for(int i=0;i<n;i++)
          sum+=arr[i];
        int prefixSum[]= new int[n];
        prefixSum[0]=arr[0];
        for(int i=1;i<n;i++)
          prefixSum[i]=prefixSum[i-1]+arr[i];
    return (left==0)?prefixSum[right]:prefixSum[right]-prefixSum[left-1];

    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */