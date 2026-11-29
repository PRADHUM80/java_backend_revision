class Voting
{
	static int eligiblForVote(int age)
	{
		if(age > 18)
		{
			System.out.println("You are Eligible For Vote :" + age);
		}
		else
		{
			System.out.println("You are not Eligible For Vote : " + age);
		}
		return age;
	
	}
	public static void main(String args[])
	{
		int age = Integer.parseInt(args[0]);
		Voting.eligiblForVote(age);
	}
}