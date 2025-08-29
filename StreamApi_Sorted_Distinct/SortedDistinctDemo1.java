package StreamApi_Sorted_Distinct;

import java.util.List;
import java.util.stream.Stream;

public class SortedDistinctDemo1 
{
    public static void main(String args[])
    {
    	// Print the numbers in ascending order
    	List<Integer> listOfNum = List.of(89,67,56,45,23,15);
    	listOfNum.stream().sorted().forEach(System.out::println);
    	
    	System.out.println("=====================");
    	
    	List<Integer> listOfNum1 = List.of(89,67,56,45,23,15);
    	listOfNum1.stream().sorted((i1,i2)->i2.compareTo(i1))
    	.forEach(System.out::println);
    	
    	
    	
    	System.out.println("====================");
    	Stream<String> strOfName = Stream.of("Ankit","Scot","Smith","James");
    	
    	strOfName.sorted((s1,s2)->s2.compareTo(s1)).forEach(System.out::println);
    	
    	System.out.println("==========================");
    	
    	Stream<String> s = Stream.of("Ankit","Scot","Smith","James","scot","Smith");
    	
    	s.distinct().sorted((s1,s2)-> s2.compareTo(s1))
    	   .forEach(System.out::println);
    	;
    }
}
