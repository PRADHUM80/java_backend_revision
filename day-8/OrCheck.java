class OrCheck
{
	public static void main(String args[])
	{
		int number = 500;
		int check = Integer.parseInt(args[0]);
		int small = 10;
		int big = Integer.parseInt(args[1]);
		System.out.println("Condition:1" + (check < number));
		System.out.println("Condition:2" + (small < big));
		System.out.println((check < number ) || (small < big));
	}
}