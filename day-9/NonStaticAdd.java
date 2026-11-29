class NonStaticAdd
{
	public int add(int num1, int num2, int res)
	{
		System.out.println("Sum is " + res);
		return res;
	}
	
	public static void main(String args[])
	{
		int num1 = Integer.parseInt(args[0]);
		int num2 = Integer.parseInt(args[1]);
		int res = num1 + num2;
		
		NonStaticAdd sum = new NonStaticAdd();
		sum.add(num1, num2, res);
		
	}
		
		
}
