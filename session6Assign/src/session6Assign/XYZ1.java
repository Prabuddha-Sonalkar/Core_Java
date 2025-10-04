package session6Assign;

import java.util.Scanner;
class Faculty{
 int facultyid;
 double salary;
 void display(){
  System.out.println("Faculty ID = "+facultyid+" Salary = "+salary);
 }
}
class FullTimeFaculty extends Faculty{
 double basic,allowance;
 void input(){
Scanner sc=new Scanner(System.in);
 System.out.print("Enter Faculty ID : ");
 facultyid=sc.nextInt();
 System.out.print("Enter Basic : ");
 basic=sc.nextDouble();
 System.out.print("Enter Allowance : ");
 allowance=sc.nextDouble();
 salary=basic+allowance;
 }
 void display(){
  super.display();
  System.out.println("Basic = "+basic+" Allowance = "+allowance);
 }
}
class PartTimeFaculty extends Faculty{
 int hour,rate;
 void input(){
Scanner sc=new Scanner(System.in);
 System.out.print("Enter Faculty ID : ");
 facultyid=sc.nextInt();
 System.out.print("Enter Hours : ");
 hour=sc.nextInt();
 System.out.print("Enter Rate : ");
 rate=sc.nextInt();
 salary=hour*rate;
 }
 void display(){
  super.display();
  System.out.println("Hours = "+hour+" Rate = "+rate);
 }
}
public class XYZ1{
 public static void main(String args[]){
 FullTimeFaculty f1=new FullTimeFaculty();
 FullTimeFaculty f2=new FullTimeFaculty();
 PartTimeFaculty p1=new PartTimeFaculty();
 PartTimeFaculty p2=new PartTimeFaculty();
 System.out.println("Enter FullTime Faculty 1:");
 f1.input();
 System.out.println("Enter FullTime Faculty 2:");
 f2.input();
 System.out.println("Enter PartTime Faculty 1:");
 p1.input();
 System.out.println("Enter PartTime Faculty 2:");
 p2.input();
 System.out.println("Faculty Details:");
 f1.display();
 f2.display();
 p1.display();
 p2.display();
 }
}
