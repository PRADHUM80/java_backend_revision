class TernOperators
{
	public static void main(String args[])
	{
		int marks = Integer.parseInt(args[0]);
		
		String res = (marks >= 35 ) ? "Pass" : "fail";
		
		System.out.println(res);
	}
}