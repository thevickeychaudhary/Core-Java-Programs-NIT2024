package Enum;

class Test7 
{
	enum Season   
	{
	SPRING, SUMMER, WINTER, FALL, RAINY
	}

	public static void main(String[] args) 
	{
		Season[] s = Season.values();
		
		for(Season x : s)
		{
			System.out.println(x);
		}
		
		
		
	}
}

//values() method added by compiler, is used to fetch all the enum constants.