package StreamApi_Map;

import java.util.Arrays;
import java.util.List;

public class MapDemo3 
{
   public static void main(String args[])
   {
	   // fetch first character of list string
	   
	   List<String> aslist = Arrays.asList("Jaya","Arnav","Vibha","Aryan");
	   
	   aslist.stream().map(str->str.charAt(0))
	   .forEach(System.out::print);
	   
   }
}
