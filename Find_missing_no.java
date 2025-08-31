import java.util.*;

public class Find_missing_no
{
   public static void main(String ss[])
   {
     
	  
	  int arr[] = new int[]{1,3,2,4,6,8,9,7};
	  
	  Arrays.sort(arr);
	  int flag = 0;
	  int ans = 0;
	  
	  for(int i=0;i<9;i++)
	  {
	     if(arr[i] != (i+1))
		 {
		    flag = 1;
			ans = i+1;
			break;
		 }
	  }
	  
	  System.out.println("Missing ele is " + ans);
   }
}