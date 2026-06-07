class fibonacci_series{
	public static void main(String[] args)
	{
		int n=5;
		int fib1=0;
		int fib2=1;
		int fib3= fib1+fib2;
		while(n>0)
		{
			if(n==1){//only nth value
			System.out.println(fib1);
			}
			fib1=fib2;
			fib2=fib3;
			fib3=fib1+fib2;
			n--;
		}
			
	}
}