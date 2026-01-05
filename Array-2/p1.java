//  Count Equal and Divisible Pairs in an Array 
// Given a 0-indexed integer array `nums` of length `n` and an integer `k`, return the number of 
// pairs `(i, j)` where `0 <= i < j < n`, such that `nums[i] == nums[j]` and `(i * j)` is divisible by `k`. 
 
// * **Example 1:** 
//     * **Input:** `nums = [3,1,2,2,2,1,3], k = 2` 
//     * **Output:** `4` 
// * **Constraints:** 
//     * `1 <= nums.length <= 100` 
//     * `1 <= nums[i], k <= 100`

import java.util.HashMap;

class Solution{
    public static void main(String[]args){
        int[]nums={3,1,2,2,2,1,3};
        int k=2;
        int result=countPair(nums,k);
        System.out.println(result);
    }

    public static int countPair(int[]nums,int k){
        HashMap<Integer,Integer>hm = new HashMap<>();
        int count=0;
       
        for(int i=0;i<nums.length;i++){
            int num=nums[i];
            for(int j=0;j<i;j++){
                if (num==nums[j]&& (i*j%2==0)) {
                    count++;
                    
                }
            }

        }
        return count;
    }
}