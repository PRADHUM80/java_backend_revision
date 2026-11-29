class PriveMain
{
	public static void main(String args[])
	{
		System.out.println(" Private Main() is Started :");
		
		// Calling placeOrder() method of OrderManage....
		PriveOrder obj = new PriveOrder();
		
		//Calling The Methods..
		//obj.placeOrder("I phone 18");  //error: placeOrder(String) has private access in PriveOrder obj.placeOrder("I phone 18");
		
		// Print..
		System.out.println("Order Value is : " + obj.orderValue);
		
		System.out.println(" Private Main() is Ended");
	}
}
		
		
		
		