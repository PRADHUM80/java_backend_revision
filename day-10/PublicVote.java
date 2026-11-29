class PublicVote
{
	public void checkAge(int age)
	{
		if(age >= 18)
		{
			System.out.println("Eligible for Vote :");
		}
		else
		{
			System.out.println("Not Eligible For Vote : ");
		}
	
	}
	public static void main(String args[])
	{
		PublicVote vote = new PublicVote();
		int age = Integer.parseInt(args[0]);
		vote.checkAge(age);
	}
}