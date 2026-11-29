package com.revised.abstraction.task;

//OrderService encapsulates the internal workflow and achieves abstraction
public class OrderService 
{
	// Public method: Only this functionality is exposed to outside classes
	public void placeOrder(String itemName, int qantity)  // abstraction....
	{
		validateOrder(itemName, qantity);
        processPayment(itemName, qantity);
        updateInventory(itemName, qantity);
        sendNotification(itemName, qantity);
	}
	
	// Core internal functionalities: Hidden using private access modifiers
    private boolean validateOrder(String itemId, int quantity) 
    {
        System.out.println("Validating item availability and quantity...");
        return true;
    }
    
//    Core Functionalities
    private boolean processPayment(String itemName, int qantity)
    {
    	System.out.println("Deducting payment from user account...");
		return true;
    }
    
//    Core Functionalities
    private boolean updateInventory(String itemName, int qantity)
    {
    	System.out.println("Updating database and reducing stock in inventory...");
    	return true;
    }
    
//    Core Functionalities
    private void sendNotification(String itemName, int qantity)
    {
    	System.out.println("Dispatching confirmation SMS/Email...");
    }
}
