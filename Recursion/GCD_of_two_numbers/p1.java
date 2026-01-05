class Demo{
public static void main(String[]args){
int A=24;
int B=36;
int result=gcdNum(A,B);
System.out.print(result);
}
public static int gcdNum(int A,int B){
if(B==0){
return A;
}
return gcdNum(B,A%B);
}
}
//12