package com.kodewala.constructor;

public class RectangleArea {

	int length;
	int width;
	
	RectangleArea(int length, int width)
	{
		this.length = length;
		this.width = width;	
	}
	
	void display()
	{
		System.out.println("Enter length : " + length);
		System.out.println("Enter Width : " + width);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		RectangleArea obj = new RectangleArea(50, 20);
		int area = obj.length * obj.width;
		System.out.println("Area : " + area);

	}

}
