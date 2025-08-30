public class Count_digits
{
    public static void main(String ss[])
	{
	   int no = 12345;
	   int cpno = no;
	   
	   int count = 0;
	   
	   
	   while(cpno > 0)
	   {
		   count++;
		   cpno = cpno / 10;
	   }
	   
	   System.out.println("No of digits in number is" + count);
	}
}