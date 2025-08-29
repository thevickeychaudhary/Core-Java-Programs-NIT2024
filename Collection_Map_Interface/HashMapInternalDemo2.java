package Collection_Map_Interface;

import java.util.HashMap;

record Manager(Integer id, String managerName)
{
	
}

public class HashMapInternalDemo2
{
     public static void main(String args[])
     {
    	 Manager m1 = new Manager(11,"Alen");
    	 Manager m2 = new Manager(11,"Alen");
    	 
    	 HashMap<Manager,String> hm = new HashMap<>();
    	 hm.put(m1, "S R Nagar");
    	 hm.put(m2, "Ameerpet");
    	 System.out.println(hm.size());
     }
}
