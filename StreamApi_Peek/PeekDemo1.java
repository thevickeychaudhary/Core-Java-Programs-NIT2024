package StreamApi_Peek;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class PeekDemo1 
{
   public static void main(String args[])
   {
	   List<String> listOfCity = Arrays.asList("Hyd","Chennai","Pune","Indore");
	   Stream<Integer> LengthOfCity = listOfCity.stream()
			   .peek(city->System.out.println("Fetching from Original :"+city.toUpperCase()))
			   .map(str->str.length());
	   
	   LengthOfCity.forEach(System.out::println);
			   
	   
   }
}
