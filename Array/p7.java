public class p7 {
    public static void main(String[]args){
        int[]arr={10,20,30,40,50};

            System.out.print("number at even index: ");
        for(int i=0;i<arr.length;i++){
            if(i%2==0){
                System.out.print(arr[i]+" ");
            }
        }
         System.out.print("number at odd index: ");
        for(int i=0;i<arr.length;i++){
            if(i%2!=0){
                System.out.print(arr[i]+" ");
            }
        }
    }
    
}
