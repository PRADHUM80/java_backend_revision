class Square
{
	public static void main(String args[])
	{
		int side = Integer.parseInt(args[0]);
		int result = side * side;
		Square.numberOfSquare(side, result);
		
	}
	static int numberOfSquare(int side, int result)
	{
		System.out.println("Square of This number is  " + " : " + result);
		return result;
	}
		

}