class Demo{
    public static void main (String[]args){
        int[]arr={2,6,5,8,11};
        int[] result=array(arr);
        for (int i=0;i<arr.length;i++) {
            System.out.print(result[i]);
            
        }
     
        System.out.println(array(arr));
    }
public static int[] array(int[]arr){
     for (int i=0;i<arr.length;i++){
         for (int j=i+1;j<arr.length;j++){
            if(arr[i]==arr[j]){
                return new int[]{i,j};

            }
}
}
 return new int[]{-1,-1};
}
}