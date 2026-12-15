class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n=nums.length;
        int max=0;
        int ans[]=new int[n-k+1];
        Deque<Integer> queue = new ArrayDeque<>();
        int p=0;
        if(k==1)return nums; 
        for(int i=0,j=0;j<n;j++)
        {
                while(!queue.isEmpty()&& nums[j] > nums[queue.getLast()]){
               queue.removeLast();}
                queue.add(j);
              if(j-i+1 ==k)
              {
               ans[p++]=nums[queue.peekFirst()];
               if(queue.getFirst()==i)
                queue.removeFirst();
               i++;
              }
          
       
        }
return ans;
    }
}