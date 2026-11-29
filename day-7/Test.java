class Test
{
	int value = 2;
	static int value2 = 45;
	
	static Test t = new Test(); // 
	
	public static void main(String args[])
	{
		System.out.println(t.value);
		System.out.println(Test.value2);
		Test.checkIng();
	}
	
	public static void checkIng()
	{
		System.out.println(t.value);
		System.out.println(Test.value2);
	}
		
}