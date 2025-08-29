package Shallow_Copy;

class Product 
{
	private int productId;
	private String productName;
	
	public Product()
	{
		productId = 0;
		productName = null;
	}

	public Product(int productId, String productName) 
	{
		super();
		this.productId = productId;
		this.productName = productName;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + "]";
	}
	
}

public class DeepCopyDemo 
{
	public static void main(String[] args) 
	{
		Product p1 = new Product(111, "Laptop");
		
		Product p2 = new Product();   // shallow copy
		//Product p2 = p1;            // deep copy 
		p2.setProductId(p1.getProductId());
		p2.setProductName(p1.getProductName());
		
		System.out.println("Before Modification...");
		System.out.println(p1);
		System.out.println(p2);
		
		System.out.println("After Modification...");
		p1.setProductId(222);
		p1.setProductName("Camera");
		System.out.println(p1);
		System.out.println(p2);
		

	}

}

