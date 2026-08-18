
import java.util.HashMap;
import java.util.Map;

 class TwoSum{ 
    public static int[] sums(int[] arr,int target)
    {
        Map<Integer,Integer> Arr=new HashMap<>();
        for(int i=0;i<arr.length;i++)
        {
            Arr.put(arr[i],i);
        }
        for(int i=0;i<arr.length;i++)
        {
            int diff=target-arr[i];
            if(Arr.containsKey(diff) && Arr.get(diff)!=i)
            {
                return new int[]{i,Arr.get(diff)};
            }
        }
        return new int[0];
    }
 }
