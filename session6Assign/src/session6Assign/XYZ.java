package session6Assign;

class OneBHK{
 double roomArea,hallArea,price;
 OneBHK(){
  roomArea=0;
  hallArea=0;
  price=0;
 }
 OneBHK(double r,double h,double p){
  roomArea=r;
  hallArea=h;
  price=p;
 }
 void show(){
  System.out.println("Room1 Area = "+roomArea+" Hall Area = "+hallArea+" Price = "+price);
 }
}
class TwoBHK extends OneBHK{
 double room2Area;
 TwoBHK(){
  super();
  room2Area=0;
 }
 TwoBHK(double r1,double r2,double h,double p){
  super(r1,h,p);
  room2Area=r2;
 }
 void show(){
  super.show();
  System.out.println("Room2 Area = "+room2Area+" Price = "+price);
 }
}
public class XYZ{
 public static void main(String args[]){
 TwoBHK f1=new TwoBHK(120,100,200,500000);
 TwoBHK f2=new TwoBHK(130,110,210,600000);
 TwoBHK f3=new TwoBHK(140,120,220,700000);
 f1.show();
 f2.show();
 f3.show();
 double total=f1.price+f2.price+f3.price;
 System.out.println("Total price of all flats = "+total);
 }
}
