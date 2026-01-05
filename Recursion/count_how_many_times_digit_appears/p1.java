class Demo{
public static void main (String[]args){
int N =7172317;
int D=7;
int count=0;
int result=appearNum(N,D,count);
System.out.print(result);
}
public static int appearNum(int N,int D, int count){
if (N==0)
return count;

if (N%10==D)
count++;

return appearNum(N/10,D,count);
}
}
//3
