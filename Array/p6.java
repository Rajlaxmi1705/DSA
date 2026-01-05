//  Print elements at even and odd indices 
 
// **Problem:** Given an array of integers `nums`, print all elements located at even indices and all 
// elements located at odd indices. 
 
//   * **Input Example:** 
//     ``` 
//     [10, 20, 30, 40, 50] 
//     ``` 
//   * **Output Example:** 
//     ``` 
//     Elements at even indices: 10 30 50 
//     Elements at odd indices: 20 40 


public class p6 {
    public static void main(String[]args){
        int[]arr={10,20,30,40,50};
        System.out.print("Element at even index: ");
        for(int i=0;i<arr.length;i++){
            if(i%2==0){
                System.out.print(arr[i]+" ");
            }
        }
        System.out.print("Element at odd index: ");
        for(int i=0;i<arr.length;i++){
            if(i%2 !=0){
            System.out.print(arr[i]+" ");

        }
    }
    
    }
}


