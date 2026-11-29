class ProtectVariable
{
	protected int number;
	
	public static void main(String args[])
	{
		ProtectVariable obj = new ProtectVariable();
		
		int number = Integer.parseInt(args[0]);
		
		obj.number = number;
		
		int res = obj.number;
		
		System.out.println("ProtectVariable : " + res);
	}
}