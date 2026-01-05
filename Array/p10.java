class Demo{
    public static void main(String[]args){
       int[]nums={1,2,3};
       int result=maxProduct(nums);
       System.out.println(result); 
    }
    public static int maxProduct(int[]nums){
        int maxproduct=Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i+1; j < nums.length; j++) {
                for (int k = j+1; k < nums.length; k++) {
                    int product=nums[i]*nums[j]*nums[k];
                    
                
                if (product>maxproduct) {
                    maxproduct=product;
                    
                }
               
            }
            }
        }
         return maxproduct;
    }
}