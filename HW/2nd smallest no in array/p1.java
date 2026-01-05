import java.util.*;
class Demo{
    public static void main (String[]args){
        int[]arr={1,2,4,7,7,5};
        int result=secondSmalletst(arr);
  	System.out.print(result);
 
    }
    public static int secondSmalletst(int[]arr){
        Arrays.sort(arr);
        int num=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=num){
                return arr[i];
            }
            
        }
         return -1;

            }
       }
//tc:O(nlogn)
//sc:O(1)
    