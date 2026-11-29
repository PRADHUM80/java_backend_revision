package com.Revision.Banking;

public abstract class Payment 
{
	protected String customerName;
    protected double amount;
    
	public Payment(String customerName, double amount) 
	{
		this.customerName = customerName;
		this.amount = amount;
	}
    
	// Abstract method
	/**
	 * Bcz -- Abstract Methods No Body.
	 * abstract class → We cannot create its direct object.
			abstract void pay() → Method without a body.
			showDetails() → Normal method with implementation.
			protected → Accessible in subclasses and same package.
			
			
			Hide Core Functionality Show essintials Details.
	 */
    public abstract void pay();
    
 // Concrete method
    public void showDetails() 
    {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Payment Amount: " + amount);
    }

}
