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

public class SearchElement {
    public static void main(String[]args){
        int[]nums={10,20,30,40};
        int x=30;
        int result=searchElement(nums,x);
        System.out.println(result);
    }
    public static int searchElement(int[]nums,int x){

        for(int i=0;i<nums.length;i++){
        
            if (nums[i]==x) {
                return i;
                
            }
        }

        return -1;
    }
}
