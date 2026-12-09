class Solution {
    public int maximumPopulation(int[][] logs) {
     int ans[]= new int[2051];
     for(int[] k:logs)
     {
        int left=k[0],right=k[1];
        for(int i=left;i<right;i++)
         ans[i]++;
     }
     int max=0,a=0;
     for(int i=0;i<2050;i++)
     {
        if(ans[i]>max)
        {
            max=ans[i];
            a=i;
        }
     }
// for(int i=0;i<2051;i++)
//   System.out.println(i+" "+ans[i]);
    return a;
    }
}