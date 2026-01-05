// ### 2\. Print array in reverse order 
 
// **Problem:** Given an array `nums`, print its elements in reverse order. 
 
//   * **Input Example:** 
//     ``` 
//     [1, 2, 3, 4, 5] 
//     ``` 
//   * **Output Example:** 
//     ``` 
//     5 4 3 2 1 
//     ``` 
class Reverse{
    public static void main(String[]args){
        int[]arr={1,2,3,4,5};
        for(int i=arr.length-1;i>0;i--){
            System.out.print(i+" ");
        }
    }
}