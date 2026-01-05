import java.util.Scanner;

public class p5 {
    public static void main(String[]args){
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter array size");
         int n=sc.nextInt();
         int[]arr=new int[n];
         System.out.println(n);
         for(int i=0;i <n;i++){
                arr[i]=sc.nextInt();
         }
         int evencount=0;
         int oddcount=0;
         for(int i=0;i<arr.length;i++){
                if(arr[i]%2==0){
                    evencount++;
                }else{
                    oddcount++;
                }
             }
             System.out.println(evencount);
             System.out.println(oddcount);
            }
        }
