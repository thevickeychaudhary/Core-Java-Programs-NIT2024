package Record_Class_Java17_Features;

public record ProductRecord(Integer productId, String productName)
{
	
	//to validate Outer world data (Compact constructor)	
	public ProductRecord
	{
	   if(productId <= 0)
	   {
		   System.err.println("Invalid Id");
	   }
	   
	}

}
