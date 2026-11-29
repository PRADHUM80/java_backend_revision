class Tern
{
	public static void main(String args[])
	{
        int minAge = 18;
		int maxAge = 60;
		
		int userAge = Integer.parseInt(args[1]);
		String name = args[0];
		
		System.out.println("Applying DL for : " + name);
		
		System.out.println("Condition1 : " + (minAge < userAge));
		System.out.println("Condition2 : " + (maxAge > userAge));
		
		System.out.println("Allowed to Apply for DL :" + ((minAge < userAge) && (maxAge > userAge)));
		
		//Ternary Op..
		
		String message = minAge < userAge ? "Allowed" : "Not Allowed";
		System.out.println(message);
	}
}