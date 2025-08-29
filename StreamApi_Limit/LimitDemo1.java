package StreamApi_Limit;

import java.util.List;

public class LimitDemo1 
{
    public static void main (String args[])
    {
    	List<String> of = List.of("Rohit","Virat","Gill","Pant");
    	of.stream().limit(2).forEach(System.out::println);
    }
}
