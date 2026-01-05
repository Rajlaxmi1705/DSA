class Demo{
    public static void main(String[]args){

    
    int N=231;
    int result=productDigit(N);
    System.out.print(result);
    }
    public static int productDigit(int N) {
        if(N==0)
            return 1;
        
        return (N%10)*productDigit(N/10);
        
    }
}
//o/p=6


