package StreamApi_Map;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

record Product(Integer pid,String pname)
{
	
}


public class MapDemo4
{
	public static void main(String args[])
	{
		// fetch the name of the product from the product object
		
		Set<String> coll = getProductList().stream()
				.map(product -> product.pname())
				.collect(Collectors.toSet());
		
		System.out.println(coll);
				
			
	}
	
	public static List<Product> getProductList()
	{
	ArrayList<Product> listofProduct = new ArrayList<>();
	listofProduct.add(new Product(111,"Camera"));
	listofProduct.add(new Product(222,"Mobile"));
	listofProduct.add(new Product(333,"CHARGER"));
	listofProduct.add(new Product(444,"Laptop"));
	
	return listofProduct;
	}
}
