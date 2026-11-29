class Even
{
	static int checkEvenNumber(int num, int res)
	{
		if(res == 0)
		{
			System.out.println(num + ": Is Even No");
		}
		else
		{
			System.out.println(num + " : Is Odd No");
		}
		return res;
	}
	
	public static void main(String args[])
	{
		int num = Integer.parseInt(args[0]);
		int res = num % 2;
		
		Even.checkEvenNumber(num ,res);
	}
			
}