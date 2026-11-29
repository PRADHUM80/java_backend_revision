package com.revised.override3;

public class Netflix 
{
	/*
	 * 1. Method Name Should be Same.
	 * 2. Type of Order and Number of Arguments are Same.
	 * 3. Return Type should be Same . (Except --> Covrient)...
	 * 4. AccessModifiers --> Should be Same Or Widen( public --> Public,
	 *    protected --> protected, public .) ..or Not reduced..
	 * 5. Private Method Cannot be Override.
	 * 6. Exception.
	 */
	
	public String signUp(String email, String pass)
	{
		System.out.println("Netflix. signUp(String email, String pass)..");
		return "Some String ";
	}
}

class Login extends Netflix
{
	@Override
	public String signUp(String email, String pass)
	{
		System.out.println("Login Successfully...");
		return "someString";
	}
	
//	@Override
//	static String signUp(String email, String pass)
//	{
//		System.out.println("Static  ..(String email, String pass)");
//		return "Some String";
//	}
	
	/*
	 * -> We cannot override static methods, as we cannot inherit static methods.
	 */
}
