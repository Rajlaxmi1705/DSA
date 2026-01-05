class Demo{
public static void main(String[]args){
int N=12345;
int result=reverseNum(N);
}
public static int reverseNum (int N){
if (N==0)
return 0;
System.out.print(N%10);
return reverseNum(N/10);
}
}

