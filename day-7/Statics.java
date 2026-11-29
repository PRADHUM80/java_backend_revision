// 3. Static Variable....
// static variable is Common of every variable..



class Account
{
	int balance = 100; // Instance Variable.
	
	static int intRate = 5; // Static Variable.
	public static void main(String args[])
	{
		Account acc = new Account();
		System.out.println("Instance Variable : " + acc.balance);
		
		//Static variable Use the Class Name and using dot OPertaor..
		System.out.println("Static Variable : " + Account.intRate);
	}
	
}