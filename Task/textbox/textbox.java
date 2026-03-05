package week4.Task.textbox;

import java.util.Scanner;

public class textbox {
	String user;
	
	public textbox() {
		// TODO Auto-generated constructor stub
	}
	public textbox(String user) {
		super();
		this.user = user;
	}

	public String getUser() {
		return user;
	}

	public void setUser() {
		System.out.println("Enter your name: ");
		String user=new Scanner(System.in).next();
		this.user = user;
	}

	public void display()
	{
		System.out.println(""" 
				=====================
				Application Log
				User: %s
				Status: %s
				=====================
				""".formatted(user,((user==null||user.isBlank())?"Rejected":"Success")));
	}

}
