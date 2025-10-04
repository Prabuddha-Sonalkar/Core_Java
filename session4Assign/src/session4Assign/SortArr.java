package session4Assign;

import java.util.*;

public class SortArr {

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
		
		System.out.println("Array before sorting as follows");
		for(int i=0;i<sortArr.length;i++)
		{
			System.out.print(sortArr[i]+" ");
		}
		
//		Arrays.sort(sortArr);
//		System.out.println("\nArray After sorting as follows");
//		for(int i:sortArr)
//		{
//			System.out.print(i+" ");
//		}
		
		for(int i=0;i<sortArr.length;i++)
		{
			for(int j=0;j<sortArr.length;j++)
			{
				if(sortArr[i]<sortArr[j])
				{
					int temp=sortArr[i];
					sortArr[i]=sortArr[j];
					sortArr[j]=temp;
				}
			}
		}
		
		
		System.out.println("\nAfter Sorting ASC");
		for(int i:sortArr)
		{
			System.out.print(i+" ");
		}
		
		for(int i=0;i<sortArr.length;i++)
		{
			for(int j=0;j<sortArr.length;j++)
			{
				if(sortArr[i]>sortArr[j])
				{
					int temp=sortArr[i];
					sortArr[i]=sortArr[j];
					sortArr[j]=temp;
				}
			}
		}
		
		
		System.out.println("\nAfter Sorting DESC");
		for(int i:sortArr)
		{
			System.out.print(i+" ");
		}
		
		
		
		sc.close();
		
		
		
	}
}
