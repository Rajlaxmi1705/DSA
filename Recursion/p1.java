class Demo{
	public static void main(String[]args){
		int n = 5;
		int a = 1;
		int sum = 0;
		int ans = fun(n,a,sum);
		System.out.println(ans);
	}
	
	static int fun(int n , int a,int sum){
		if(a == n+1){
			return 2;
		}
		
		sum = a + fun(n,a+1,sum);
		
		return sum;
	}
}