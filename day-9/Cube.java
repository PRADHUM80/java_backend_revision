class Cube
{
	static int numberOfCube(int side , int result)
	{
		System.out.println("Cube is : " + result);
		return result;
	}
	public static void main(String args[])
	{
		int side = Integer.parseInt(args[0]);
		int result = side * side * side;
		Cube.numberOfCube(side, result);
	}
	


}