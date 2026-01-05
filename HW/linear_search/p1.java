class Demo{
    public static void main(String[]args){
        int[]arr={1,2,3,4,5};
        
    }
    public static int array(int[]arr){
        int j=-1;
        int num=3;
        for(int i=0;i<arr.length;i++){
            if (arr[i]==num){
                return i;

            }
        }
        return j;
    }
}