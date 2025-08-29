package StreamAPI;

import java.util.Arrays;


public class Filter_Divisible
{
	   public static void main(String args[])
	     {
	    	 Integer []numbers = {10,20,30,45,60,75,90,100};
	    	 
	    	 //filtering numbers divisible by both 3 and 5
	    	 
	    
	    	 
	    	 Object[] array1 = 
	    			 Arrays.stream(numbers).filter(n-> n % 3==0 && n % 5==0)
	    			 .toArray();
	    	 System.out.println(Arrays.toString(array1));
	     }
	     
}
