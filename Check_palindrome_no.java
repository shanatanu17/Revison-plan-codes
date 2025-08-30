public class Check_palindrome_no
{
    public static void main(String ss[])
	{
	    int no = 123321;
		int cpno = no;
		
		int rev = 0;
		
		
		while(cpno != 0)
		{
		  int ld = cpno % 10;
		  rev = rev * 10 + ld;
		  cpno = cpno /10;
		}
		
		if(rev == no)
		{
		   System.out.println("Palindrome number");
		}
		else
		{
		   System.out.println("NOt palindrome number");
		}
	}
} 