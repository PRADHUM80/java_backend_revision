class PrivateVariable
{
	private int number;
	
	public static void main(String args[])
	{
		PrivateVariable obj = new PrivateVariable();
		
		obj.number = Integer.parseInt(args[0]);
		
		System.out.println("Java Private Number is : " + obj.number);
	}
}