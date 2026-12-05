class Solution {
    public String resultingString(String s) {
        Stack<Character> stk = new Stack<>();
        for(char k:s.toCharArray())
        {
            if(!stk.isEmpty()&& (Math.abs(stk.peek()-k)==1||Math.abs(stk.peek()-k)==25))
              stk.pop();
            else
        stk.push(k);
        }
        
        StringBuilder st=new StringBuilder("");
        for(Character k:stk)
         st.append(k);
    return new String(st);
       
    }
}