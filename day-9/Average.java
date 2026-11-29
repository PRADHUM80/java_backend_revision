class Average
{
	static int calculateAvg(int firstNumber ,int secondNumber, int avg)
	{
		System.out.println("Average is : " + avg);
		return avg;
	}
	public static void main(String args[])
	{
		int firstNumber = Integer.parseInt(args[0]);
		int secondNumber = Integer.parseInt(args[1]);
		int avg = (firstNumber + secondNumber) / 2;
		Average.calculateAvg(firstNumber, secondNumber, avg);
	}
}