class Tet
{
	int value = 2;
	static int value2 = 45;
	
	
	public static void main(String args[])
	{
		Tet t = new Tet();
		System.out.println(t.value);
		System.out.println(Tet.value2);
		
		Tet.doSomeThing(t); //class Reference...
	}
	
	public static void doSomeThing(Tet t)
	{
		
		System.out.println(Tet.value2);
		System.out.println(t.value);
	}
}