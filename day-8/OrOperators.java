class OrOperat
{
	public static void main(String args[])
	{
		int amountByUser = Integer.parseInt(args[0]);
		int amount = 1;
		int maxAmount = 2000;
		
		System.out.println("Condition 1 :" + (amountByUser > amount));
		System.out.println("Condition 2 :" + (amountByUser < maxAmount));
		
		System.out.println(amountByUser > amount || amountByUser < maxAmount);
	}
}