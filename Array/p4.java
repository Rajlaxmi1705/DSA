// 5\. Count even and odd numbers in an array 
 
// **Problem:** Given an array of integers `nums`, count and print the total number of even and 
// odd elements. 
 
//   * **Input Example:** 
//     ``` 
//     [1, 2, 3, 4, 5, 6] 
//     ``` 
//   * **Output Example:** 
//     ``` 
//     Even count: 3 
//     Odd count: 3 


public class p4 {
    public static void main(String[]args){
        int[]arr={1,2,3,4,5,6};
        int Evencount=0;
        int Oddcount=0;


        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                Evencount++;
            }else{  
                Oddcount++;
            }
        }
        System.out.println("Even count : "+Evencount);
         System.out.println("Odd count : "+Oddcount);
    }
    
}
