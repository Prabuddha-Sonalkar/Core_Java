package session4;

import java.util.Scanner;

public class ArrayDemo2 {
	
	public static void main(String... args)
	{
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no. of rows of for 2D Array");
		int row=sc.nextInt();
		int col=sc.nextInt(); 
		int arr[][]=new int[row][col];
		
		int arr2[][]= {{1,2},{3,4,5},{6,7,8,9}};
		
		System.out.println("Enter the elements of 2D array");
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				arr[i][j]=sc.nextInt();
			}
		}
		
		System.out.println("Entered elements of 2D array are");
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				System.out.print(arr[i][j]+"\t");
			}
			System.out.println();
		}
		
	
		System.out.println("Entered elements of 2D array2 are");
		for(int i[]:arr2)
		{
			for(int j:i)
			{
				System.out.print(j+"\t");
			}
			System.out.println();
		}
		
		sc.close();
		
	}

}
