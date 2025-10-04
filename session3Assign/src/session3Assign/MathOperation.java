package session3Assign;
import java.util.Scanner;
class MathOperation{
 double x,y,r;
 void init(){
Scanner sc=new Scanner(System.in);
 System.out.print("Enter X : ");
 x=sc.nextDouble();
 System.out.print("Enter Y : ");
 y=sc.nextDouble();
 }
 void add(){
 r=x+y;
 }
 void multiply(){
 r=x*y;
 }
 void power(){
 r=Math.pow(x,y);
 }
 void display(){
 System.out.println("Result = "+r);
 }
 public static void main(String args[]){
MathOperation m=new MathOperation();
 m.init();
 m.add();
 m.display();
 m.multiply();
 m.display();
 m.power();
 m.display();
 }
}
