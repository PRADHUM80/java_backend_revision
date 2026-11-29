class College
{
	String name;
	String course;
	int marks;
	
	static String collegeName = "SIET";
	
	public static void main(String args[])
	{
		College clg = new College();
		clg.name = "Pradhum Kumar";
		clg.course = "CSE";
		clg.marks = 90;
		System.out.println("Name : " + clg.name);
		System.out.println("Course : " + clg.course);
		System.out.println("Marks : " + clg.marks);
		System.out.println("CollegeName : " + College.collegeName);
		
		
		
		College clg2 = new College();
		clg2.name = "Sahbaj";
		clg2.course = "IT";
		clg2.marks = 95;
		System.out.println("Name : " + clg2.name);
		System.out.println("Course : " + clg2.course);
		System.out.println("Marks : " + clg2.marks);
		
		System.out.println("CollegeName : " + College.collegeName);
	}
}