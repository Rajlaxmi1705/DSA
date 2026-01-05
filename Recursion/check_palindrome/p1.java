class Demo{
public static void main(String[]args){
int n=121;
int rev=0;	
boolean result=palindromeNum(n,rev,n);
System.out.print(result);
}
public static boolean palindromeNum(int n,int rev,int num){
if(n==0){
return rev==num;
}
return palindromeNum(n/10,rev*10+n%10,num);
}
} 