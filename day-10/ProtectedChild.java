class Parent
{
	protected int age;
	
}

class Child extends Parent
{
	public static void main(String args[])
	{
		Child obj = new Child();
		int age = Integer.parseInt(args[0]);
		
		obj.age = age;
		
		System.out.println("Age is : " + obj.age);
	}
}