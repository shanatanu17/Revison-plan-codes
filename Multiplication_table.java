import java.util.*;

public class Multiplication_table
{
   public static void main(String ss[])
   {
      Scanner sc = new Scanner(System.in);
	  
	  int no = sc.nextInt();
	  
	  for(int i=1;i<=10;i++)
	  {
	     System.out.println(no * i);
	  }
   }
}