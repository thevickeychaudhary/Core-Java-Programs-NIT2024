package StreamAPI;

import java.util.stream.Stream;

public class StreamClosed 
{
   public static void main(String args[])
   {
	   Stream<String> ss = Stream.of("Raj","Scott","Smith","Alen");
	   ss.forEach(System.out::println);
	   
	   System.out.println("---------------");
	   
	   ss.forEach(System.out::println);
	   
   }
}
