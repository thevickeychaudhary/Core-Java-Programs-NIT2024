package poly_instance_operator;



class Payment
{
	public double makePayment(double amount)
	{
		return amount;
	}
}

class UPI extends Payment
{
	@Override
	public double makePayment(double amount)
	{
		System.out.println("Making a payment of "+amount+" through UPI");
		return amount;
	}
	
	public void offer()
	{
		System.out.println("Make first payment and get 100 RS");
	}
}

class CreditCard extends Payment
{
	@Override
	public double makePayment(double amount)
	{
		System.out.println("Making a payment of "+amount+" through Credit Card");
		return amount;
	}
	
	public void offer()
	{
		System.out.println("Make first payment and get holiday ticket");
	}
}

public class DynamicPolyInstanceOf 
{
	public static void main(String[] args) 
	{
		Payment p = null;		
		p = new UPI();
		acceptPayment(p);
		
		System.out.println("..................");
		
		p = new CreditCard();
		acceptPayment(p);

	}
	
	public static void acceptPayment(Payment payment)
	{
		if(payment instanceof UPI)
		{
			UPI u = (UPI) payment;
			u.makePayment(20000);
			u.offer();
		}
		
		else if(payment instanceof CreditCard)
		{
			CreditCard cc = (CreditCard) payment;
			cc.makePayment(35000);
			cc.offer();
		}
	}

}