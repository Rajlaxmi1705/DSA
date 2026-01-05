class Demo{
    public static void main(String[]args){
        int[]arr={1,2,3,4,5,6};
        int result=array(arr);
        System.out.print(result);


    }
    public static int array(int[]arr){
        int temp=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==temp){
                temp=arr[i];

            }
            return arr[i];
        }
        return temp;
    }
}