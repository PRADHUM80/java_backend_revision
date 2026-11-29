package com.revised.loop;

public class UserMain {

	public static void main(String[] args) {
		
		User user1 = new User("Pradhum", "8084267802");
		User user2 = new User("Shubham", "8546641346");
		User user3 = new User("Balu", "85466864346");
		User user4 = new User("Ajay", "90046641346");
		User user5 = new User("Neha", "798055416446");
		
		
		User users[] = new User[5];
		
		users[0] = user1;
		users[1] = user2;
		users[2] = user3;
		users[3] = user4;
		users[4] = user5;
	
        for (int i = 0; i < users.length; i++)
        {
           System.out.println(users[i].name + " : " + users[i].number);
		
        }
	}

}
