package wrapperclass_unboxing;

class BufferTest 
{
	public static void main(String[] args) 
	{		
		Byte i = 127;
		Byte j = 127;
		System.out.println(i==j);
		System.out.println(i.equals(j));
		
		Integer a = 128;
		Integer b = 128;
		System.out.println(a==b);
		System.out.println(a.equals(b));
		
		Integer p = 130;
		Integer q = 130;
		System.out.println(p.equals(q));	
		
	}
}
