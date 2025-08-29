package StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FilterDemo1 
{
   public static void main(String args[])
   {
	   List<Integer> listofnum = Arrays.asList(1,2,3,4,5);
	   
	   // WIHOUT STREAM API
	   List<Integer> evenlist = new ArrayList<>();
	   
	   for(Integer num : listofnum)
	   {
		   if(num % 2==0)
		   {
			   evenlist.add(num);
		   }
	   }
	   
	   evenlist.forEach(System.out::println);
	   
	   System.out.println("----------");
	   
	   //Stream Api
	   
	   listofnum.stream().filter((num)->num%2==0)
	   .forEach(System.out::println);
	   
	   
	   
	   
   }
}
