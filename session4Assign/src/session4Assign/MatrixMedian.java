package session4Assign;
import java.util.Scanner;
import java.util.Arrays;
public class MatrixMedian{
 public static void main(String args[]){
	 
Scanner sc=new Scanner(System.in);
 System.out.print("Enter rows : ");
 int r=sc.nextInt();
 System.out.print("Enter cols : ");
 int c=sc.nextInt();
 int a[][]=new int[r][c];
 int arr[]=new int[r*c];
 System.out.println("Enter matrix elements:");
 int k=0;
 for(int i=0;i<r;i++){
  for(int j=0;j<c;j++){
   a[i][j]=sc.nextInt();
   arr[k++]=a[i][j];
  }
 }
 Arrays.sort(arr);
 int n=arr.length;
 double median;
 if(n%2==1){
  median=arr[n/2];
 }else{
  median=(arr[n/2-1]+arr[n/2])/2.0;
 }
 System.out.println("Median of matrix = "+median);
 }
}
