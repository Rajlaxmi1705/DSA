import java.util.*;
class Demo{
    public static void main (String[]args){
        int[]arr={-55,-54,-24,-7};
        System.out.println(largestNO(arr));
    }
    public static int largestNO(int[]arr){
         int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }
}
// o/p:-7
// TC=o(n)
// sc=o(1)