// write a program to add two number.

class Add
{
	public static void main(String args[])
	{
		String a = args[0];
		String b = args[1];
		
		// Converted a String type to Integer Type..
		int c = Integer.parseInt(a);
		int d = Integer.parseInt(b);
		System.out.println(c + d );
	}


}

//Decompiler :- byteCode to SourceCode...
//class Add {
   //public static void main(String[] var0) {
      //String var1 = var0[0];
      //String var2 = var0[1];
      //int var3 = Integer.parseInt(var1);
      //int var4 = Integer.parseInt(var2);
    //  System.out.println(var3 + var4);
  // }
//}