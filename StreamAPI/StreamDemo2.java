package StreamAPI;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class StreamDemo2 
{
    public static void main(String args[])
    {
    	
    	// Arrays.stream 
    	int []arr = {10,20,30,40,};
    	IntStream stream = Arrays.stream(arr);
    	stream.forEach(System.out::println);
    	
    	System.out.println(".................");
    	
    	long []arr1 = {10,20,30,40};
    	LongStream stream2 = Arrays.stream(arr1);
    	stream2.forEach(System.out::println);
    	
    	System.out.println("..................");
    	
    	String []str = {"Hyd","Indore","Mumbai","Pune"};
    	Stream<String> stream4 = Arrays.stream(str);
    	stream4.forEach(System.out::println);
    	
    }
}
