class Rectangle
{
	static int areaofRectangle(int length, int breath, int area)
	{
		System.out.println("Area of Rectangle is: " + area);
		return area;
	}
	public static void main(String args[])
	{
		int length = Integer.parseInt(args[0]);
		int breath = Integer.parseInt(args[1]);
		int area = length * breath;
		Rectangle.areaofRectangle(length, breath, area);
	}

}