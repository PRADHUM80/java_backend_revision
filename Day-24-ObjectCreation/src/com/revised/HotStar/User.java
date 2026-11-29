package com.revised.HotStar;

public class User 
{
	String userId;
	String userName;
	String type;
	public static int liveUserCount = 0;
	
//	constructor 1
	public User(String userId, String userName, String type) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.type = type;
	}

//	constructor 2
	public User(String userName, String type) {
		super();
		this.userName = userName;
		this.type = type;
	}

//	Constructor 3
	public User() {
	
	}
	
//	IIB --> calling
	{
		liveUserCount = liveUserCount + 1;
	}
		
}
