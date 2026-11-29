// Access the Public Modifire

class Main
{
	public static void main(String args[])
	{
		System.out.println(" Main() is Started :");
		
		// Calling placeOrder() method of OrderManage....
		OrderManage objmgmt = new OrderManage();
		
		//Calling The Methods..
		objmgmt.placeOrder("I phone 18");
		
		System.out.println("Main() is Ended");
	}
		
		
}