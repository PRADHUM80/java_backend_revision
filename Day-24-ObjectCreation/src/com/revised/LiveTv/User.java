package com.revised.LiveTv;

public class User 
{
	String channelName;
	String channelNumber;
	String channelType;
	
	public static int liveUserCount = 0;
	
//	Constructor1
	public User(String channelName, String channelNumber, String channelType)
	{
		super();
		this.channelName = channelName;
		this.channelNumber = channelNumber;
		this.channelType = channelType;
	}

//	Constructor2
	public User(String channelName, String channelType) {
		super();
		this.channelName = channelName;
		this.channelType = channelType;
	}

//	Constructor3
	public User() 
	{
		
	}
	
	
//	Instance block Objects..
	{
		liveUserCount = liveUserCount + 1;
	}
	
	
	
}
