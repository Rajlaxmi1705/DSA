class Demo{
      public static void main(String[]args){
        int[]arr={7,1,5,3,6,4};
        int result=array(arr);
        System.out.print(result);
     }
     public static int array(int[]arr){
        int maxProfit=0;
        int minProfit=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            // min=Math.min(min,arr[i]);
            // max=Math.max(max,arr[i]);
       
        if(arr[i]<minProfit){
            minProfit=arr[i];
        }else if(arr[i]-minProfit>maxProfit){
            maxProfit=arr[i]-minProfit;
        }
    }
          return maxProfit;
     }
  
}
//5