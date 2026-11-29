class RelOpCheckMarks
{
	public static void main(String args[])
	{
		int marks = Integer.parseInt(args[0]);
		if(marks > 40)
		{
			System.out.println("This Student is Passed :" + marks);
		}
		else
		{
			System.out.println("This Student is Failed :" + marks);
		}
	}
}