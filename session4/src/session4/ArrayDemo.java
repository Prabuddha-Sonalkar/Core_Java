package session4;

import java.util.Scanner;

public class ArrayDemo {
	
	public static void main(String... args)
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the size of array");
		int size=sc.nextInt();
		int arr[]=new int[size];
		
		System.out.println("Enter the elments of array:");
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		
		System.out.println("Entered Elments of array are as follows:");
		for(int i:arr)
		{
			System.out.print(i+" ");
		}
		
		sc.close();
		
	}

}
