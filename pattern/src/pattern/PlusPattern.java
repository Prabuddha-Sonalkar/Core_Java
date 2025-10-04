package pattern;

import java.util.*;

public class PlusPattern{
	
	public static void main(String... args)
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the size of row or col");
		int n=sc.nextInt();
		
//		if(n%2==0)
//		{
//			System.out.println("Enter valid odd no!!!");	
//		}else {
//			
//			int mid=n/2;
//			
//			for(int i=0;i<n;i++)
//			{
//				for(int j=0;j<n;j++)
//				{
//					if(i==mid || j==mid)
//						System.out.print("*");
//					else
//						System.out.print(" ");
//				}
//				System.out.println();
//			}
//			
//		}
		
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n;j++)
			{
				if(i==(n/2))
					System.out.print("+ ");
				else if(j==(n/2))
					System.out.print("+ ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}
		
		
		
		
		
		sc.close();
		
	}
	
}
