package StreamApi_Peek;

import java.util.stream.IntStream;

public class PeekDemo2 
{
    public static void main(String args[])
    {
    	int[] array = IntStream.of(2,4,6,8,10)
    		.peek(n->System.out.println())
    		.map(n->n*n)
    		.peek(n-> System.out.println("After Square "+n)).toArray();
    	
    	System.out.println(array);
    }
}
