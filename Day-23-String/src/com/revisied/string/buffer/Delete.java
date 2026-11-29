package com.revisied.string.buffer;

public class Delete {

	public static void main(String[] args) {
		
		StringBuffer sb = new StringBuffer("Java123Developer");
		sb.delete(4, 7);
		System.out.println(sb);

	}

}
