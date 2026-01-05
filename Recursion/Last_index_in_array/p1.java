class Demo{
    public static void main(String[]args){
        int []arr={4,2,7,7,9};
        int key=7;
        int index=arr.length-2;
        int result=lastIndex(arr,index,key);
        System.out.println(result);
        
    }
public static int lastIndex(int[]arr,int index,int key) {
    if(index<=key){
        return index;
    }
     int num=lastIndex(arr, index, key);
     return num;
}}
//o/p:3
