package com.revised.overloading2;

public class HotstarLogin {

	public static void main(String[] args) 
	{
		Hotstar sign = new Hotstar("80884267802", 5423); // Bcz Constructor is Created..
		
		sign.doLogin("80884267802", 5423);
		sign.doLogin("pk34@gmail.com", "pk@12");
		sign.doLogin("pk80", "Pk8080", 8080);

	}

}
