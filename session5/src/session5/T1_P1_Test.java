package session5;

import java.util.*;

public class T1_P1_Test {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter First Name");
		String fName = sc.nextLine();
		System.out.println("Enter Last Name");
		String lName=sc.nextLine();
		System.out.println("Enter Age");
		int age=sc.nextInt();
		System.out.println("Enter Sub");
		String sub=sc.next();
		System.out.println("Enter yr_of_exp");
		int yr_of_exp=sc.nextInt();
		
		
		Person1 p=new Teacher1(fName,lName,age,sub,yr_of_exp);
		
		System.out.println(p);
		
		sc.close();
		
		

	
		
	}
}
