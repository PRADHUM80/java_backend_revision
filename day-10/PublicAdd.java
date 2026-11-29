// Public Access Modifires.

class PublicAdd
{
	public void add(int num1, int num2, int res)
	{
		System.out.println("Add of Two Numer is : " + res);
	}
	
	public static void main(String args[])
	{
		PublicAdd sum = new PublicAdd();
		int num1 = Integer.parseInt(args[0]);
		int num2 = Integer.parseInt(args[1]);
		int res = num1 + num2;
		sum.add(num1, num2, res);
	}
}