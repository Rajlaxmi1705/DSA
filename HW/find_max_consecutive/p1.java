class Demo{
    public static void main (String[]args){
        int[]arr={1,1,0,1,1,1};
     
        System.out.println(array(arr));
    }
public static int array(int[]arr){
int max=0;
int countOnes=0;
for(int i=0;i<arr.length;i++){
    if(arr[i]==1){
     countOnes++;
    }else{
        countOnes=0;
    }
    max= Math.max(max,countOnes);
}
return max;
}
}