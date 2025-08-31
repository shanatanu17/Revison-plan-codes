import java.util.*;

public class check_if_two_arrays_are_equal
{
    public static void main(String ss[])
	{
	   Scanner sc = new Scanner(System.in);	
	
	   int arr1[] = new int[5];
	   int arr2[] = new int[5];
	   
	   System.out.println("Enter array 1 elements ");
	   for(int i=0;i<arr1.length;i++)
	   {
	      arr1[i] = sc.nextInt();
	   }
	   
	   
	   System.out.println("Enter the array 2 elements");
	   for(int i=0;i<arr2.length;i++)
	   {
	      arr2[i] = sc.nextInt();
	   }
	   
	   
	   int i=0;
	   int flag = 0;
	   
	  while(i < arr1.length)
	   {
	      if(arr1[i] != arr2[i])
           {
		      flag = 1;
			  break;
		   }		  
		   i++;
	   }
	   
	   if(flag == 1)
	   {
	      System.out.println("NOt equal");
	   }
	   else
	   {
	      System.out.println("Equal");
	   }
	   
	   
	   
	   
	   
	   
	   
	   
	}
}