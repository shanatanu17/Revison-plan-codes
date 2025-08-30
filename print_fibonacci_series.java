public class print_fibonacci_series
{
    public static void main(String ss[])
	{
	    int n = 10;
		
		int i=2;
		
		int fib0 = 0;
		int fib1 = 1;
		
		System.out.print(fib0+" ");
		System.out.print(fib1+" ");
		
		
		while(i < n)
		{
		    int ans = fib0 + fib1;
			System.out.print(ans+" ");
			fib0 = fib1;
			fib1 = ans;
			i++;
		}
	}
}