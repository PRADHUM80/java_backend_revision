package com.revisied.string.finals;

/*
 * final class cannot be extends.
 * final method cannot be override.
 * final methid cannot be changes.
 * 
 */
class AccountMgmt // This class cannot become a parent.
{
	final int UPI_LIMIT = 100000; // Constant in jaava.
	
	public final void doSomething1()
	{
//		error here 
//		UPI_LIMIT = 200000; // able to change the value
	}
	
	public void doSomething2()
	{
//		Some function.........
	}
}

class Account extends AccountMgmt
{
	
	
	@Override
	public void doSomething2()
	{
//		bizz logic......
	}
}


public class Driver {

	public static void main(String[] args) {
		
	}

}
