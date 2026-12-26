class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
     boolean arr[]=new boolean[101];
     //Arrays.fill(arr,false);
     for(int k:bulbs)
        arr[k]=!arr[k];
   // bulbs.clear();
   List<Integer> l = new ArrayList<>();
    for(int i=1;i<=100;i++)
     if(arr[i])
       l.add(i);
return l;
    }
}