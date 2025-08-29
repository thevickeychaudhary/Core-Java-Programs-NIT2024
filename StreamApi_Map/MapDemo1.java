package StreamApi_Map;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MapDemo1 
{
    public static void main(String args[])
    {
    	ArrayList<Integer> listOfNum = new ArrayList<>();
    	listOfNum.add(12);
    	listOfNum.add(90);
    	listOfNum.add(15);
    	listOfNum.add(34);
    	listOfNum.add(29);
    	listOfNum.add(29);
    	
        System.out.println("Original Data :"+listOfNum);
    	
    	List<Integer> list = listOfNum.stream().map(num->num+10).
    			toList();//collect(Collectors.toList()); 
    	
    	System.out.println(list);
    	
    }
}
