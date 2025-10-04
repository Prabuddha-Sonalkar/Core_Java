package session1Assign;

import java.util.*;

public class RevNo {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
        
		System.out.println("Enter a no to print its reverse");
		int n=sc.nextInt();	
		 
		int rev = 0;
		while(n>0) {rev=rev*10+n%10; n/=10;}
		System.out.println("Reverse no="+rev);
		sc.close();
	}

}
