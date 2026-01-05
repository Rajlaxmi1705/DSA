class Demo{
    
     public static void main(String[]args){
        int[]arr={3,2,3};
        int result=array(arr);
        System.out.print(result);
     }
     public static int array(int[]arr){
        int candidate=0;
        int votes=0;
         for(int i=0;i<arr.length;i++){
            if(votes==0){
                 candidate=arr[i];
                votes=1;
            } else if(arr[i]==candidate){
                votes++;
            }else{
                votes--;
            }
             
            }
            return candidate;
     }
}
