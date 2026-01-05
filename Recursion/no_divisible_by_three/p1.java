class Demo{
public static void main(String[]args){
int n=10;
int a=1;
int D=3;
divNum(n,a,D);
}

public static void divNum(int n,int a,int D){

if(n==a)
return ;

if(a%D==0)
System.out.print(a+" ");

 divNum(n,a+1,D);
}
}
//3 6 9

