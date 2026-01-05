class Demo{
    public static void main(String[]args){
        int[]arr={1,0,2,3,0,4,0,1};
        int[]result=array(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(result[i]);
        }
    }
    public static int[] array(int[] arr){
        int []temp=new int[arr.length];
        int ind=0;
        for(int i=0;i<arr.length;i++){
            if (arr[i]!=0) {
                temp[ind]=arr[i];
                ind++;
            }
        }
        return temp;
    }
}