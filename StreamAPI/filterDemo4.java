package StreamAPI;

import java.util.List;
import java.util.stream.Collectors;

public class filterDemo4 
{
	// wap to accept all the names from collection whose length is greater than 3 and convert into list
	
    public static void main(String args)
    {
       List<String> list1 = List.of("Raj","Scott","Sky","Ram");	
       List<String> collect = list1.stream().filter(str->str.length()>3)
    	.collect(Collectors.toList());
       System.out.println(collect);
    }
}
