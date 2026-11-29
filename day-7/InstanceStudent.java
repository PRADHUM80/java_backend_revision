class InstanceStudent
{
	String name = "Pradhum Kumar";
	int age = 21;
	int marks = 90;
	
	public static void main(String args[])
	{
		//Creating Object..
		InstanceStudent student = new InstanceStudent();
		
		System.out.println("Name : " + student.name);
		System.out.println("age :" + student.age);
		System.out.println("Marks :" + student.marks);
	}
}