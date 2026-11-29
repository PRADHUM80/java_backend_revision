// Scope inside Private...

class PriveScope
{
	private int orderValue = 12000;
	
	 public void placeOrder(String itemName)
	{
		// Using Obj..
		PriveScope ps = new PriveScope(); // here can also create a obj...
		//Private ...
		System.out.println("Order Value is : "  + ps.orderValue);
		
		//OR This Keyword...
		
		
		// Without Create Obj. We can Access .Throug. This KeyWords.. This is showing Current cls...
		System.out.println("Order Value is : "  + this.orderValue);
		
		System.out.println("Placing an Order for : " + itemName);
	}
}