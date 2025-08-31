import java.util.*;

public class Second_largest_3_solutions
{
    public static void main(String ss[])
	{
	   Scanner sc = new Scanner(System.in);
	   
	   int arr[] = new int[5];
	   
	   System.out.println("Enter the array elements");
	   for(int i=0;i<arr.length;i++)
	   {
	      arr[i] = sc.nextInt();
	   }
	   
	   
	 // 1 ....Uing 2 loops -->   
	 /*  
	   
	   
	   // 1. find max element
	   
	   int max = Integer.MIN_VALUE;
	   
	   for(int i=0;i<arr.length;i++)
	   {
	       if(arr[i] > max)
		   {
		      max = arr[i];
		   }
	   }
	   
	   
	   int secmax = -1;
	   
	   // 2 . find out second maximum
	   
	   for(int i=0;i<arr.length;i++)
	   {
	      if(arr[i] != max && arr[i] > secmax)
		  {
		     secmax = arr[i];
		  }
	   }
	   
	   if(secmax != -1)
	   {
		  System.out.println("Second largest ele in array is " + secmax);   
	   }
	   else
	   {
		   System.out.println("Second maximum is not present in array ");
	   }
	   
	   
	   */
	   
	   
	   
	   ///////////////////////////////////////////////////////////////////////////////////////////////////////////
	   
	   //2  . Using Single pass
	   
	   
	   int max = arr[0];
	   int secmax = Integer.MIN_VALUE;
	   
	   
	   for(int i=1;i<arr.length;i++)
	   {
		   if(arr[i] > max)
		   {
			   secmax = max;
			   max = arr[i];
		   }
		   
		   else if(arr[i] != max && arr[i] > secmax)
		   {
			   secmax = arr[i];
		   }
	   }
	   
	   System.out.println("Second largets element in array is  " + secmax);
	   
	   
	   
	   
	   // 3.........My logic
	   
	   /*
	   
	   class Solution {
    public int getSecondLargest(int[] arr) {
        
        int n = arr.length;
        
        
        Arrays.sort(arr);
        
        
        int max = arr[n-1];
        
        int j = n-2;
        
        
        while(j >= 0)
        {
            if(arr[j] != max)
            {
                return arr[j];
            }
            else
            {
                j--;
            }
        }
        
        return -1;
		
		
		
		
        
    }
}
	   */
	   
	   
	   
	   
	
	
	
	}
}