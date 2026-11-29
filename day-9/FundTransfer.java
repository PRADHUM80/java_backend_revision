class FundTransfer
{
	public static void main(String args[])
	{
		
		System.out.println("Entered The main()");
		//Calling the Method And Passing The Values (Input)..
		boolean result = FundTransfer.doTransaction(10, "9090909090", "12341234");
		
		System.out.println("Is Txn Successful ? " + result);
		
		System.out.println("Ending main()");
	
	
	
	}
	
	
	static boolean doTransaction(int amountToBeTxn, String senderAccNo, String reciverAccNo)
	{
		System.out.println("Entered doTransaction()");
		
		System.out.println("Input Received " + " " + amountToBeTxn + " " + senderAccNo + " " + reciverAccNo);
		// Some Bizz Logic Which will Perform the Txn....
		
		System.out.println("Exit doTransaction()");
		return true;
	
	
	
	
	}

	

}