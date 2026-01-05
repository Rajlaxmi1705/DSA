 class Demo {
    public static void main(String[] args) {
        int[]arr={1,0,2,3,0,4,0,1};
        int[]result=array(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(result[i]);
        }
        
    }
    public static int[] array(int[]arr){
        int j=0;
        for(int i=0;i<arr.length;i++){

            if(arr[i]!=0){
                int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
                j++;
            }
        }
         return arr;
    }

    
} 
    

