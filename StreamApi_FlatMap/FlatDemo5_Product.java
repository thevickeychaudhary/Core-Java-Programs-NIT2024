package StreamApi_FlatMap;

import java.util.Arrays;
import java.util.List;

class Product
{
	private Integer pid;
	private List<String> listProd;
	public Product(Integer pid, List<String> listProd) {
		super();
		this.pid = pid;
		this.listProd = listProd;
	}
	@Override
	public String toString() {
		return "Product [pid=" + pid + ", listProd=" + listProd + ", getPid()=" + getPid() + ", getListProd()="
				+ getListProd() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
				+ super.toString() + "]";
	}
	public Integer getPid() {
		return pid;
	}
	public void setPid(Integer pid) {
		this.pid = pid;
	}
	public List<String> getListProd() {
		return listProd;
	}
	public void setListProd(List<String> listProd) {
		this.listProd = listProd;
	}
	
}

public class FlatDemo5_Product {

	public static void main(String[] args) 
	{
		List<Product> listofProd = Arrays.asList(
    		   new Product(1,Arrays.asList("Laptop","Mobile")),
    		   new Product(2,Arrays.asList("Pen","Paper")),
    		   new Product(3,Arrays.asList("Ball","Bat")),
    		   new Product(4,Arrays.asList("T shirt","Jeans"))
    		   
    		   ); 
		
		List<String> list = listofProd.stream()
				.flatMap(prod -> prod.getListProd().stream())
				.toList();
		
		System.out.println(list);
  
	}

}
