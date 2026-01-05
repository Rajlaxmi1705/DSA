class Demo{
    public static void main(String[]args){
        int[]arr={4,2,7,7,9};
        int index=0;
        int key=7;
        int result=firstIndex(arr,index,key);
        System.out.print(result);

    }
    public static int firstIndex(int[]arr,int index ,int key){
        if(arr[index]==key){
            return index;
        }
    int num=firstIndex(arr,index+1,key);
    return num;
    }
}
//o/p:2