package Collection_Properties;

import java.util.*;
import java.io.*;

public class PropertiesDemo1 
{
	public static void main(String[] args) throws IOException
	{
	 FileReader reader = new FileReader("D:\\new\\db.properties");
		
		 Properties p = new Properties();		 
		 p.load(reader);
		 
		 String driver = p.getProperty("driver");
		 String userName = p.getProperty("userName");
		 String password = p.getProperty("password");
		 
		 System.out.println(driver); 
		 System.out.println(userName);
		 System.out.println(password);
		   
	   
	   

	}

}
