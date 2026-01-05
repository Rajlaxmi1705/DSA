// Calculate average of array elements 
 
// **Problem:** Given an array of integers `nums`, calculate and print the average of its elements. 
 
//   * **Input Example:** 
//     ``` 
//     [10, 20, 30] 
//     ``` 
//   * **Output Example:** 
//     ``` 
//     20.0


public class p8 {
    public static void main(String[]args){
        int[]arr={10,20,30};
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];

        }
        double average=sum/arr.length;
        System.out.println(average);

    }
}
