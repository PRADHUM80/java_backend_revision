class LoginAnd
{
	public static void main(String args[])
	{
		String userName = args[0];
		int pass = Integer.parseInt(args[1]);
		
		if(userName.equals("admin") && (pass == 1234))
		{
			System.out.println("Login Successful");
		}
		else 
		{
			System.out.println("Login Failed:" );
		}
	}
}