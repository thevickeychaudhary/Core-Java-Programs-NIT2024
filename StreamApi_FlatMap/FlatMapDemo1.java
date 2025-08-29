package StreamApi_FlatMap;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapDemo1
{
   public static void main(String args[])
   {
	   List<String> ind = Arrays.asList("Rohit","Virat");
	   List<String> pak = Arrays.asList("Afridi","Babar");
	   
	   List<List<String>> list = Arrays.asList(ind,pak);
	   
	   System.out.println(list);
	   
	   System.out.println("--------------------------");
	   
	   List<String> list2 = list.stream().flatMap(ele->ele.stream()).collect(Collectors.toList());
	   
	   System.out.println(list2);
    }
}
