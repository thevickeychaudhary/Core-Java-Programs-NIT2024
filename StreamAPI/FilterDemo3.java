package StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FilterDemo3 
{
   public static void main(String args[])
   {
	   // awp to accept only odd numbers from the collection where duplicate are not allowed
	   List<Integer> numbers = Arrays.asList(1,2,3,4,5,1);
	   Set<Integer> collect = numbers.stream().filter(num->num%2==1)
			   .collect(Collectors.toSet());
	   System.out.println(collect);
	   
   }
}
