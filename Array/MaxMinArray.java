// #### 4\. Find the maximum and minimum element 
 
// **Problem:** Given an array of integers `nums`, find and print the maximum and minimum 
// elements in the array. 
 
//   * **Input Example:** 
//     ``` 
//     [5, 8, 2, 10, 3] 
//     ``` 
//   * **Output Example:** 
//     ``` 
//     Maximum: 10 
//     Minimum: 2 
//     ```
public class MaxMinArray {
    public static void main(String[] args) {
        // Example array
        int[] nums = {5, 8, 2, 10, 3};

        // Assume first element as both max and min
        int max = nums[0];
        int min = nums[0];

        // Traverse array
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
            if (nums[i] < min) {
                min = nums[i];
            }
        }

        // Print results
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
    }
}
