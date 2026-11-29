// write a java Program Calcuate marks...

class Marks
{
	public static void main(String args[])
	{
		String html = args[0];
		String java = args[1];
		String py = args[2];
		String js = args[3];
		
		int a = Integer.parseInt(html);
		int b = Integer.parseInt(java);
		int c = Integer.parseInt(py);
		int d = Integer.parseInt(js);
		
		System.out.println( a + b + c + d);
	}



}