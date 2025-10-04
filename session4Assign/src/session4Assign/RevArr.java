package session4Assign;

import java.util.Scanner;

public class RevArr {

	public static void main(String... args)
	{
		Scanner sc=new Scanner(System.in);
		int sum=0;
		
		System.out.println("Enter the size of array");
		int size=sc.nextInt();
		
		int sortArr[]=new int[size];
		
		System.out.println("Enter the elements of array");
		for(int i=0;i<sortArr.length;i++)
		{
			sortArr[i]=sc.nextInt();
		}
		
		
		System.out.println("Entered elements of array as follows");
		for(int i=0;i<sortArr.length;i++)
		{
			System.out.print(sortArr[i]+" ");
		}
		
		System.out.println("\nReverse array as follows");
		for(int i=sortArr.length-1;i>=0;i--)
		{
			System.out.print(sortArr[i]+" ");
		}
		
	}
}
