public class p3 {
    public static void main(String[]args){
        int[]arr={5,7,9,7,3};
        int Max=arr[0];
        int min=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>Max){
                Max=arr[i];
            }
            if (arr[i]<min) {
                min=arr[i];
                
            }
        }
        System.out.println("max is: "+Max);
        System.out.println("min is: "+min);
    }

    
}
