//  Search for an element in array (Linear Search) 
 
// **Problem:** Given an array of integers `nums` and a target integer `x`, find if `x` is present in 
// the array. Return the index of `x` if found, otherwise return -1. 
 
//   * **Input Example:** 
//     ``` 
//     nums = [10, 20, 30, 40], x = 30 
//     ``` 
//   * **Output Example:** 
//     ``` 
//     2 
//     ```



public class p9 {
    public static void main(String[]args){
        int[]arr={10,20,30,40};
        int index=-1;

        int x=30;
        for(int i=0;i<arr.length;i++){
            if (arr[i]==x) {
               index=i;
                break; 
            }
        
        }
        System.out.println(index);
    }
    
}
