package session1Assign;

import java.util.*;

public class ArmstrongNo {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter no to check Armstrong or not");
		int n=sc.nextInt();
		
		int newNo=0,r,temp=n;
		
		while(n>0) {r=n%10; newNo+=r*r*r; n/=10; }
		
		if(newNo==temp)
			System.out.println("Armstrong");
		else
			System.out.println("Not Armstrong");
		
		sc.close();
			
	}

}
