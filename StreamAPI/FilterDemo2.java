package StreamAPI;

import java.util.List;

public class FilterDemo2 
{
   public static void main(String args[])
   {
	   List<String> list = List.of("Vicky","Ram","Aryan","Vikram");
	   
	   list.stream().filter(str->str.startsWith("V"))
	   .forEach(System.out::println);
	   
	   
   }
}
