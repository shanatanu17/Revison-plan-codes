public class print_primes
{
    public static void main(String ss[])
	{
	   
	   int no = 100;
	   
	   for(int j=1;j<=no;j++)
	   {
		  int count = 0;
		  
		  int tempno = j;
		  
		  for(int i= 1;i<=tempno;i++)
		  {
			  if(tempno % i == 0)
			  {
				  count++;
			  }
		  }
		  
		  if(count == 2)
		  {
			  System.out.print(tempno+" ");
		  }
	   }
	}
}