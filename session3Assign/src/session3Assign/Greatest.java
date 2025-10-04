package session3Assign;

import java.util.Scanner;

public class Greatest {
	
	public static void main(String... args)
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter 3 no's");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		
		int res=(a>b) ? ((a>c) ? a:c) : ((b>c) ? b:c);
		sc.close();
		
		 System.out.println("Greatest number = " + res);
	}

}

