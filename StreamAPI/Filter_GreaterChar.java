package StreamAPI;

import java.util.Arrays;

public class Filter_GreaterChar
{
  public static void main(String args[])
  {
	  String []words = {"Scott","Raj","Riya","Smith","Stream"};
	  
	 Arrays.stream(words).filter(word -> word.length()>4)
	                  .forEach(System.out::println);
	 
  }
}
