package session5;

import java.util.*;

public class Person {
	
	private String fName;
	private String lName;
	private int age;
	protected Scanner sc=new Scanner(System.in);
	
	public void getData() {
		System.out.println("Enter First Name");
		fName=sc.nextLine();
		System.out.println("Enter Age");
		age=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Last Name");
		lName=sc.nextLine();
	
		
	}
	
	public void display()
	{
		System.out.println("Name= "+fName+" "+lName);
		System.out.println("Age= "+age);
	}
}


