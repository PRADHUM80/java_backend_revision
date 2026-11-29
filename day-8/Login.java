class AndJob
{
	public static void main(String args[])
	{
		int age = Integer.parseInt(args[0]);
		int vote = Integer.parseInt(args[1]);
		
		System.out.println("Condition : 1" + (age > 18));
		System.out.println("Condition : 2" + (vote > 18));
		
		System.out.println((age > 18) && (vote > 18));
	}
}
		