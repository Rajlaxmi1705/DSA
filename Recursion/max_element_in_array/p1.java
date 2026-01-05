class Demo{
    public static void main(String[]args){

    
    int []arr={2,5,9,1,6};
    int index=arr.length-1;
    int result=maxArray(arr,0);
    System.out.print(result);
    }
    public static int maxArray(int []arr,int index) {
        if(index==arr.length-1){
            return arr[index];
    }
int maxNum=maxArray(arr,index+1);
return Math.max(arr[index],maxNum);
}
}

        
        
        
    

//o/p=9 


