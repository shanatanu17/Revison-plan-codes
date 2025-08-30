public class Reverse_Number
{
   public static void main(String ss[])
   {
     int no = -1234;
	 int cpno = no;
	 
	 int rev = 0;
	 
	 
	 while(cpno != 0)
	 {
	   int ld = cpno % 10;
	   rev = rev * 10 + ld;
	   cpno = cpno / 10;
	 }
	 
	 System.out.println("Reverse of a number is " + rev);
	 
	 
	 
   }
}