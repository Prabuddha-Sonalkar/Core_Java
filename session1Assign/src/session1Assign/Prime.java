package session1Assign;

import java.util.*;

public class Prime {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the no. to check prime or not");
		int n=sc.nextInt();
		int flag=0;
		for(int i=2;i<=n/2;i++)
		{
			if(n%2==0) {flag=1; break;}
		}
		System.out.println(flag==0? "No="+n+ " is prime no" : "No="+n+" is not prime no" );
	    sc.close();	
	}

}
