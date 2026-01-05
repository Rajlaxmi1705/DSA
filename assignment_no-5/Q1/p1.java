class Demo{
public static void main(String[]args){
    int[]arr={3,1,2,2,2,1,3};
   int result=array(arr);
    System.out.print(result);

}
public static int array(int[]arr){
    int count=0;
    int k=2;
    for(int i=0;i<arr.length-1;i++){
        for( int j=i+1;j<arr.length;j++){
            if(arr[i]==arr[j] ){
                if(i*j%k==0){
             count++;
                }
               

            }
        }
    }
    return count;
}

}
// o/p=4