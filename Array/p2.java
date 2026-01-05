// \. Find the sum of all array elements 
 
// **Problem:** Given an array of integers `nums`, find and print the sum of all its elements. 
 
//   * **Input Example:** 
//     ``` 
//     [10, 20, 30, 40] 
//     ``` 
//   * **Output Example:** 
//     ``` 
//     100 

public class p2 {
    public static void main(String[]args){
        int[]arr={10,20,30,40};
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        System.out.print(sum);
    }
}
