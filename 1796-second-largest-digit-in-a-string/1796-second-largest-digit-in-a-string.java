class Solution {
    public int secondHighest(String s) {
      int n=s.length();
      List<Character>l =new ArrayList<>() ;
      for(char c:s.toCharArray())
     {
        if(Character.isDigit(c) && !l.contains(c)){l.add(c);}     
     }
     l.sort(Comparator.reverseOrder());
    // System.out.println(l);
     n= l.size();
    if(n>=2)return l.get(1)-'0';
    return -1;
    }
}