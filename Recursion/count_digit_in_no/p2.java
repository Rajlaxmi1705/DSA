class Demo{
public static void main (String[]args){
   int N=7789;
  int count= printNum(N);
 System.out.print( ""+count);
}
public static int printNum(int N){
    if(N==0){
        return 0;
    }
  return 1+ printNum(N/10);
  
}}