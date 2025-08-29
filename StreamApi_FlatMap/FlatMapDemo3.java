package StreamApi_FlatMap;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


public class FlatMapDemo3 
{
   public static void main(String args[])
   {
	   List<Integer> primeNum = Arrays.asList(5,7,9);
	   List<Integer> evenNum = Arrays.asList(6,7,10);
	   List<Integer> oddNum = Arrays.asList(11,6,5);
	   
	   Set<Integer> collect1 = Arrays.asList(primeNum,evenNum,oddNum)
			   .stream().flatMap(list -> list.stream())
			   .collect(Collectors.toSet());
	   
	   System.out.println(collect1);
   }
}
