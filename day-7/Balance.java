// Types of Variable.
// 1. Local Variable.
// 2. Instance Variable.
// 3. Static Variable.


// 1. Local Variable :- inside a method , constructor,
// local variable store in STACK... 


class Balance
{
	public static void main(String args[])
	{
		int amount = 200; // Local Variable
		
		System.out.println("Total Amount is : " + amount);
	}
	
	
	// outside of main method create a another method then check output....
	
	//void checkBalance() // inside method 
	//{
	//	System.out.println("CheckB alance : " + amount);// error: cannot find symbol System.out.println("CheckBalance : " + amount);
	//}
	
	void checkBalance(int amount) // inside method 
	{
		System.out.println("CheckBalance : " + amount);
	}

}