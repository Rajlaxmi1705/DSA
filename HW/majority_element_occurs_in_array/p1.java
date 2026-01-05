class Demo{
    public static void main(String[]args){
        int[]arr={3,2,3};
        int result=array(arr);
        System.out.print(result);

    }
    public static int array(int[]arr){
        // int N=3;
        int count=0;
        int num=0;
    for (int i=0;i<arr.length;i++){
            if(count==0){
                num =arr[i];


            }
            if(arr[i]==num){
                count++;
            
            }else{
                 count--;
            }
        }
        return num;

    }
}