// Range of byte Data Type .. (-128 to 127)....
// Default Value = 0...


class DataTypes
{
	public static void main(String args[])
	{
		byte amount = 100;
		System.out.println("Amount is: " + amount);
		
		byte max = 127;
		System.out.println("Max Value : " + max);
		
		byte min = -128;
		System.out.println("Min Value : " + min);
		
		//byte price = 200; // error: incompatible types: possible lossy conversion from int to bytebyte price = 200;
		//System.out.println("Total Price : " + price);
		
	}
}