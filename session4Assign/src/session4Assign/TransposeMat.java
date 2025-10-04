package session4Assign;

import java.util.*;

public class TransposeMat {
	
	
	public static int[][] transpose(int[][] matrix, int row,int col)
	{
		int trans[][]=new int[col][row];
		for(int i=0;i<matrix.length;i++)
		{
			for(int j=0;j<matrix[0].length;j++)
			{
				trans[j][i]=matrix[i][j];
			}
		}
		return trans;
		
	}
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the rows and col");
		int row=sc.nextInt();
		int col=sc.nextInt();
		int matrix[][]=new int[row][col];
		
		System.out.println("Enter elements of 2D array");
		for(int i=0;i<matrix.length;i++)
		{
			for(int j=0;j<matrix[0].length;j++)
			{
				matrix[i][j]=sc.nextInt();
			}
		}
		
		System.out.println("Your elments is array are");
		for(int i=0;i<matrix.length;i++)
		{
			for(int j=0;j<matrix[0].length;j++)
			{
				System.out.print(matrix[i][j]+" ");
			}
			System.out.println();
		}
		
		int res[][]=transpose(matrix,row,col);
		System.out.println("Transpose array are as follows");
		for(int i=0;i<matrix[0].length;i++)
		{
			for(int j=0;j<matrix.length;j++)
			{
				System.out.print(res[i][j]+" ");
			}
			System.out.println();
		}
		
	}
	
	

}
