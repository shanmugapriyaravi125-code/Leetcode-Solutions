class Solution {
    public int totalFruit(int[] fruits) {
 int n=fruits.length; 
int arr[]=new int[n];
List<Integer> l = new ArrayList<>();
if(n==1)return 1;
int max=0;
int items=0;
for(int i=0,j=0;j<n;j++)
{
     if(!l.contains(fruits[j]))
      l.add(fruits[j]);
    if(l.size()>2)
    {
         
        while(i<j-1) 
        {
            arr[fruits[i]]--;
          

            items-=1;
              if(arr[fruits[i]]==0){ 
                l.remove(l.indexOf(fruits[i]));
                i++;
            break;
            }
            i++;


        }
    }
   
  items+=1;
  max=Math.max(max,items);
  arr[fruits[j]]++;
}
    return max;
    }
}