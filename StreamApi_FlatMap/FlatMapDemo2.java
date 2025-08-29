package StreamApi_FlatMap;

import java.util.Arrays;
import java.util.List;

public class FlatMapDemo2 
{
   public static void main(String args[])
   {
	   List<String> list1 = Arrays.asList("A","B","B","D");
	   List<String> list2 = Arrays.asList("G","H","B","J");
	   List<String> list3 = Arrays.asList("Z","X","A","T");
	   
        List<List<String>> list = Arrays.asList(list1,list2,list3);
        
        System.out.println(list);
        
        System.out.println("------------------------------");
        
        List<String> listmain = list.stream().flatMap
        		(ele->ele.stream()).toList();
        
        System.out.println(listmain);
        
   }
}
