package session4Assign;
import java.util.Scanner;

public class DuplicateCount{
 public static void main(String args[]){
Scanner sc=new Scanner(System.in);
 System.out.print("Enter size of array : ");
 int n=sc.nextInt();
 int arr[]=new int[n];
 System.out.println("Enter elements : ");
 for(int i=0;i<n;i++){
  arr[i]=sc.nextInt();
 }
 int count=0;
 for(int i=0;i<n;i++){
  for(int j=i+1;j<n;j++){
   if(arr[i]==arr[j]){
    count++;
    break;
   }
  }
 }
 System.out.println("Number of duplicate elements = "+count);
 }
}
