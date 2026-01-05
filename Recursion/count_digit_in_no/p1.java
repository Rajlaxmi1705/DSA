class Demo{
public static void main (String[]args){
   int N=12345;

  int result= printCount(N);
  System.out.print(result);

}
public static int printCount(int N){
    if(N==0){
        return 0 ;
    }
  return 1+ printCount(N/10);
 
}}

