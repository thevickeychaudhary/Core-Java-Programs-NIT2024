package Collection;

import java.util.Vector;
import java.util.function.Consumer;

public class ForEachMethodInternalDemo1 
{
    public static void main(String args[])
    {
    	Vector<String> fruits = new Vector<>();
    	fruits.add("Orange");
    	fruits.add("Apple");
    	fruits.add("Banana");
    	fruits.add("Mango");
    	fruits.add("kiwi");
    	
    	// Annoymous Inner Class
    	Consumer <String> cons = new Consumer<String>()
    	{
    	    public void accept(String fruit)
    	    {
    	    	System.out.println(fruit.toUpperCase());
    	    }
    	};
    	
    	fruits.forEach(cons);
    	
    	
    	
    }
}
