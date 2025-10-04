import java.util.Scanner;

public class DaysConvert{
 public static void main(String args[]){
Scanner sc=new Scanner(System.in);

 System.out.print("Enter days : ");
 int days=sc.nextInt();
 int years=days/365;
 days=days%365;
 int months=days/30;
 int d=days%30;
 
 System.out.println("Years = "+years);
 System.out.println("Months = "+months);
 System.out.println("Days = "+d);
 }
}
