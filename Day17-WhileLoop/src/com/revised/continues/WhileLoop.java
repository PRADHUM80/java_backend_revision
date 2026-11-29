package com.revised.continues;

public class WhileLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num = 1;
		
		while(num <= 10)
		{
			if(num == 7)
			{
				num++;
				continue;
			}
			System.out.println(num);
			num++;
		}

	}

}
