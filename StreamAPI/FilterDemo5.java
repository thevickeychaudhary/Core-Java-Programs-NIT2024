package StreamAPI;

import java.util.ArrayList;
import java.util.List;

record Emp(Integer id, String name, Double salary)
{
	
}
public class FilterDemo5 
{
   public static void main(String args[])
   {
	   ArrayList<Emp> listemp = new ArrayList<>();
	   listemp.add(new Emp(111,"Scott",56000D));
	   listemp.add(new Emp(222,"Smith",10000D));
	   listemp.add(new Emp(333,"Aryan",80000D));
	   listemp.add(new Emp(444,"Scott",10000D));
	   listemp.add(new Emp(555,"Vicky",200000D));
	   
	  List<Emp> coll= listemp.stream().filter(emp->emp.salary()>50000).toList();
	   
	   coll.forEach(System.out::println);
   }
}
