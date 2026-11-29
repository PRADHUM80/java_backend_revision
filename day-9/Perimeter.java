class Perimeter
{
	static int perimeterOfRectangle(int len , int wide, int result)
	{
		System.out.println("Perimeter of Rectangle:" + result);
		return result;
	}
	
	public static void main(String args[])
	{
		int len = Integer.parseInt(args[0]);
		int wide = Integer.parseInt(args[1]);
		int result = 2 * (len + wide);
		Perimeter.perimeterOfRectangle(len, wide, result);
	}
}