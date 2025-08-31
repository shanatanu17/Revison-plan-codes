public class find_the_frequency_of_each_element_in_an_array
{
	public static void main(String ss[])
	{
		int arr[] = new int[]{1,2,3,1,1,1,2,3,56};
		
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i] != -1)
			{
				int count = 1;
				
				for(int j=i+1;j<arr.length;j++)
				{
					if(arr[j] == arr[i])
					{
						count++;
						arr[j] = -1;
					}
				}
				
				System.out.println("Count of  "+ arr[i] + " is ---->" + count);
			}
		}
		
		
	}
}