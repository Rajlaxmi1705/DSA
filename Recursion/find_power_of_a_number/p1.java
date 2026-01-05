class Demo{
public static void main(String[]args){
int A=2;
int B=4;
int result=findPower(A,B);
System.out.print(result);
}
public static int findPower(int A,int B){
if(B==0){
return 1;
}
return A*findPower(A,B-1);
}
}
//16