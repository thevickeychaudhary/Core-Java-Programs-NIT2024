package StreamAPI;

import java.util.Arrays;
import java.util.stream.Stream;

public class Filter_StartCharacter 
{
   public static void main(String args[])
   {
	   String cities[] = {"hyderabad","Jaipur","Haryana","Indore","Chennai"};
	   
	   Stream<String> ss = Arrays.stream(cities);
	   
	   Object[] array = ss.filter(str->str.startsWith("H")).toArray();
	   
	   System.out.println(Arrays.toString(array));
   }
}
