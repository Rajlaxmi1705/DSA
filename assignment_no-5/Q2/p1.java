class Demo {
    public static void main(String[]args){
        int[]arr={-5,1,5,0,-7};
        int result=array(arr);
        System.out.print(result);
    }
    public static int array(int[]arr){
        int maxAlt=0;
        int currAlt=0;
        for(int i=0;i<arr.length;i++){
            currAlt+=arr[i];
            if(currAlt>maxAlt){
                maxAlt=currAlt;
            }

        }
         return maxAlt;
    }
    
}
