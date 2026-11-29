// Scope Main..

class PriveScopeMain
{
	public static void main(String args[])
	{
		System.out.println("PriveScopeMain Start");
		
		PriveScope ps = new PriveScope();
		
		ps.placeOrder("Google Pixle");
		
		System.out.println("PriveScopeMain End");
	}
}