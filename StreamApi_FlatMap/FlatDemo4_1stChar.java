package StreamApi_FlatMap;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class FlatDemo4_1stChar 
{
	 public static void main(String args[])
	 {
		 // featching first character
		 List<String> listname = Arrays.asList("Vicky","Gaurav","Navneet");
		 
         listname.stream().flatMap(str -> Stream.of(str.charAt(0)))
         .forEach(System.out::println);
		 
	 }
}
