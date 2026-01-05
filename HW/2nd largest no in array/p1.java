import java.util.*;
class Demo{
    public static void main (String[]args){
        int[]arr={1,2,4,7,7,5};
        
        System.out.println(array(arr));
    }
    public static int array(int[]arr){
        for(int i=0;i<arr.length-2;i++){
            if (arr[i]!=arr[arr.length-1]){
            arr[arr.length-2]=arr[i];
            break;

            }
        }
	return -1;
    }}