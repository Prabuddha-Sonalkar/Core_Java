package session4Assign;

import java.util.Scanner;

public class MinMaxArr {

	public static void main(String... args)
	{
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the size of array");
		int size=sc.nextInt();
		
		int sortArr[]=new int[size];
		
		System.out.println("Enter the elements of array");
		for(int i=0;i<sortArr.length;i++)
		{
			sortArr[i]=sc.nextInt();
		}
		
		int min=sortArr[0];
		int max=sortArr[0];
		//int a=Integer.MIN_VALUE;
		//System.out.println(a);
		for(int i=1;i<sortArr.length;i++)
		{
		   
		   if(sortArr[i]<min)
		   {
			   min=sortArr[i];
		   }
		   if(sortArr[i]>max)
		   {
			   max=sortArr[i];
		   }
		}
		System.out.println("Min ele= "+min);
		System.out.println("Max ele= "+max);
		
		
	}
}
