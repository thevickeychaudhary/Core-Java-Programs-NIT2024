package StreamAPI;

import java.util.stream.Stream;
public class StreamDemo1
{
    public static void main (String args[])
    {
    	Stream<Integer> streamNumber = Stream.of(1,2,3,4,5);
    	streamNumber.forEach(System.out::println);
    }
}
