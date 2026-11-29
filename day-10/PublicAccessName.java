// Public Access Modifiers..

class PublicAccessName
{
	public String name;

		public static void main(String args[])
		{
			PublicAccessName obj = new PublicAccessName();
			
			obj.name = args[0];
			
			System.out.println("My Name Is : " + obj.name);
		}
}