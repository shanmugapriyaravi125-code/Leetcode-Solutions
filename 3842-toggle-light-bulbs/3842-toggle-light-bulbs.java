class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
      Map<Integer,Integer>map=new HashMap<>();
      for(int k:bulbs)
      {
         map.put(k,map.getOrDefault(k,0)+1);
      }
      bulbs.clear();
      for(Map.Entry<Integer,Integer>entry:map.entrySet())
      {
         if(entry.getValue()%2!=0)
            bulbs.add(entry.getKey());
      }
      bulbs.sort(Comparator.naturalOrder());
    return bulbs;
    }
}