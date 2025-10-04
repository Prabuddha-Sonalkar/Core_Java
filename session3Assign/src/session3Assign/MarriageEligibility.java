package session3Assign;

import java.util.Scanner;

public class MarriageEligibility{
 public static void main(String args[]){
	 
Scanner sc=new Scanner(System.in);
 System.out.print("Enter age : ");
 int age=sc.nextInt();
 System.out.print("Enter gender (1 for male, 0 for female) : ");
 int gender=sc.nextInt();
 if((gender==1 && age>=21) || (gender==0 && age>=18)){
  System.out.println("Eligible for marriage");
 }else{
  System.out.println("Not eligible for marriage");
 }
 }
}
