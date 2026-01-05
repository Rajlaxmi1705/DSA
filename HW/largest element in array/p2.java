import java.util.*;
class Demo{
    public static void main (String[]args){
        int[]arr={-55,-54,-24,-7};
        
        System.out.println(array(arr));
    }
     public static int array(int[]arr){
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
	}	
           
            int max=Integer.MIN_VALUE; //storing smallest value in a given array
            for(int key:hm.keySet())
            {
                if(key>max){
                    max=key;
	 
                }
		}
 		 return max; 
       	 }

     }
//-7 
TC=O(n^2)
sc=O(1)


