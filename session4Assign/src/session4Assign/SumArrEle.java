package session4Assign;

import java.util.Scanner;

public class SumArrEle {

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
		
		
		for(int i=0;i<sortArr.length;i++)
		{
			sum+=sortArr[i];
		}
		
		System.out.println("Sum of all ele of Arr= "+sum);
		
	}
}
