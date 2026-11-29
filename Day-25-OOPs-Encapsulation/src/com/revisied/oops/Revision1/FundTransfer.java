package com.revisied.oops.Revision1;

public class FundTransfer 
{
//	Create a Encapsulation..
	
	private String accHolderName;
	private String accNo;
	private double balance;
	
//	Create Constructor...
	public FundTransfer(String accHolderName, String accNo, double balance) 
	{
		super();
		this.accHolderName = accHolderName;
		this.accNo = accNo;
		this.balance = balance;
	}
	
//	Create a Method..
	public void transferFund(int amount)
	{
		if(amount > 0)
		{
			System.out.println("Amount Should be Positive .");
		}
		else if(amount > balance)
		{
			System.out.println("Insufficent Balance..");
		}
		else
		{
			balance = balance - amount;
			System.out.println("Transfer successful!");
            System.out.println("Transferred Amount: " + amount);
		}
	}

//	Getters Setters Methods....
	public String getAccHolderName() {
		return accHolderName;
	}

	public void setAccHolderName(String accHolderName) {
		this.accHolderName = accHolderName;
	}

	public String getAccNo() {
		return accNo;
	}

	public void setAccNo(String accNo) {
		this.accNo = accNo;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	
	
}
