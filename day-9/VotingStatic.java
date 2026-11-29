class VoteStatic
{
	static int voting(int age)
	{
		if(age >= 18)
		{
			System.out.println("Eligible For Vote: ");
			return age;
		}
		else
		{
			System.out.println("Not Eligible For Vote: ");
			return age;
		}
	}
	
	public static void main(String args[])
	{
	int age = Integer.parseInt(args[0]);
	VoteStatic.voting(age);
	}
	
}
