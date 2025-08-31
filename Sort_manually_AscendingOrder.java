public class Sort_manually_AscendingOrder
{
    public static void main(String ss[])
	{
	   int arr[] = new int[]{10,5,3,-1,12 , -90, 78, -34};
	   int n = arr.length;
	   
	   
	   for(int i=0;i<n;i++)
	   {
	       for(int j=i+1;j<n;j++)
		   {
		      if(arr[i] > arr[j])
			  {
			     int temp = arr[i];
				 arr[i] = arr[j];
				 arr[j]  = temp;
			  }
		   }
	   }
	   
	   System.out.println("Array elements after sort");
	   for(int i=0;i<arr.length;i++)
	   {
	      System.out.print(arr[i]+" ");
	   }
	
	
	}
}