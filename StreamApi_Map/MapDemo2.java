package StreamApi_Map;

import java.util.stream.Stream;

public class MapDemo2
{
    public static void main(String args[])
    {
    	
    	//cube of even numbers
    	Stream<Integer> of = Stream.of(1,2,3,4,5,6,7,8,9);
    	of.filter(num->num%2==0).map(n->n*n*n).
    	forEach(System.out::println);
    }
}
