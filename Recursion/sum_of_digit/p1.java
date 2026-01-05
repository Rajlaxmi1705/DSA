class Demo{
    public static void main(String[]args){

    
    int N=1234;
    int result=sumDigit(N);
    System.out.print(result);
    }
    public static int sumDigit(int N) {
        if(N==0)
            return 0;
        
        return (N%10)+sumDigit(N/10);
        
    }
}
//o/p=10


