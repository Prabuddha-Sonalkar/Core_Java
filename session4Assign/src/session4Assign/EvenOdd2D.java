package session4Assign;
import java.util.Scanner;

public class EvenOdd2D{
 public static void main(String args[]){
	 
Scanner sc=new Scanner(System.in);
 System.out.print("Enter rows : ");
 int r=sc.nextInt();
 System.out.print("Enter cols : ");
 int c=sc.nextInt();
 int a[][]=new int[r][c];
 System.out.println("Enter elements of matrix:");
 for(int i=0;i<r;i++){
  for(int j=0;j<c;j++){
   a[i][j]=sc.nextInt();
  }
 }
 System.out.println("Even elements:");
 for(int i=0;i<r;i++){
  for(int j=0;j<c;j++){
   if(a[i][j]%2==0){
    System.out.print(a[i][j]+" ");
   }
  }
 }
 System.out.println("\nOdd elements:");
 for(int i=0;i<r;i++){
  for(int j=0;j<c;j++){
   if(a[i][j]%2!=0){
    System.out.print(a[i][j]+" ");
   }
  }
 }
 }
}
