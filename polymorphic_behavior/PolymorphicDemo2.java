package polymorphic_behavior;

class Animal1
{
	public void roam()
	{
		System.out.println("Generic Animal is roaming");
	}
}
class Lion1 extends Animal1
{
	public void roam()
	{
		System.out.println("Lion Animal is roaming");
	}
	
	public void roar()
	{
		System.out.println("Lion is roaring");
	}
}
class Dog1 extends Animal1
{
	public void roam()
	{
		System.out.println("Dog Animal is roaming");
	}
	
	public void bark()
	{
		System.out.println("Dog is Barking");
	}
}
public class PolymorphicDemo2
{
	public static void main(String[] args) 
	{
       Animal1 a = new Lion1();
       animalRoam(a);
       
       a = new Dog1();
       animalRoam(a);
	}
	
	public static void animalRoam(Animal1 animal1)
	{	    
	
	    Lion1 lion1 = (Lion1) animal1;
	    lion1.roam();
	    lion1.roar();
	    
	}

}
// In the above program when we pass Dog object then we will get Runtime Exception java.lang.ClassCastException becuase Dog can't be converted into Lion.