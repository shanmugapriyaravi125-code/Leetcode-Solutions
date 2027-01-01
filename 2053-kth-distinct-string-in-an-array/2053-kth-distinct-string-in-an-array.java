class Solution {
    public String kthDistinct(String[] arr, int k) {
        if(arr.length<k)return " ";
        int n = arr.length;
        Map<String,Integer>map = new HashMap<>();
        for(String s:arr)
         map.put(s,map.getOrDefault(s,0)+1);
         int c=0;
        for(String s:arr)
        {
            if(map.get(s)==1)
            {
                if(k==1)return s;
                else
                 k--;
            }
            
             
        } 
    return "";
    }
}