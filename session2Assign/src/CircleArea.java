import java.util.Scanner;
class CircleArea{
	
 double r,area;
 void init(){
Scanner sc=new Scanner(System.in);
 System.out.print("Enter radius : ");
 r=sc.nextDouble();
 }
 void calc(){
 area=3.14*r*r;
 }
 void display(){
 System.out.println("Area = "+area);
 }
 public static void main(String args[]){
CircleArea c=new CircleArea();
 c.init();
 c.calc();
 c.display();
 }
}
