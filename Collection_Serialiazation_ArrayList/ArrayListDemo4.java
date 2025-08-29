package Collection_Serialiazation_ArrayList;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;



public class ArrayListDemo4 
{

	public static void main(String args[]) throws IOException
	{
		ArrayList<String> list = new ArrayList<>();
		
		list.add("Vanila");
		list.add("Stwbarry");
		list.add("Butter Scotch");
	     
		//serialization
		var fout = new FileOutputStream("D:\\Naresh It\\Flvors.txt");
		var oos = new ObjectOutputStream(fout);
		
		try(oos;fout)
		{
			oos.writeObject(list);
			System.out.println("Object stored Successfully");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
         
		      // De-Serialization
		
		   var fin = new FileInputStream("D:\\Naresh It\\Flvors.txt");
		   var ois = new ObjectInputStream(fin);
		   
		   try(ois;fin)
		   {
			   @SuppressWarnings("unchecked")
			ArrayList<String> list1 = (ArrayList<String>) ois.readObject();
			   list1.forEach(System.out::println);
		   }
		   catch(Exception e)
		   {
			   e.printStackTrace();
		   }
		
	}
}
