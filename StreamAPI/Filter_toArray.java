package StreamAPI;

import java.util.Arrays;
import java.util.stream.IntStream;

public class Filter_toArray
{
     public static void main(String args[])
     {
    	 int []arr= {10,15,20,25,30,35,40,45,50};
    	 System.out.println("Original Array :"+Arrays.toString(arr));
    	 
    	 IntStream stream = Arrays.stream(arr);
    	 
    	 int []array = stream.filter(ele->ele%2==0).toArray();
    	 
    	 System.out.println(Arrays.toString(array));
     }
}
