package session1Assign;

import java.util.*;

public class Palindrome {

	public static void main(String... pts)
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter to check no is palindrome or not");
		int n=sc.nextInt();
		
		int r,sum=0,temp=n;
		while(n>0)
		{
			r=n%10;
			sum=sum*10+r;
			n/=10;
		}
		System.out.println(sum==temp? "No="+temp+" is palindrome" : "No="+temp+" is not palindrome");
		sc.close();
	}
	
	
}
