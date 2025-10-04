package session3Assign;

class Person{
 String name;
 int age;
 Person(){
  age=18;
 }
 Person(String n,int a){
  name=n;
  age=a;
 }
 void display(){
  System.out.println("Name = "+name);
  System.out.println("Age = "+age);
 }
 public static void main(String args[]){
 Person p1=new Person();
 p1.name="Alice";
 p1.display();
 Person p2=new Person("Bob",25);
 p2.display();
 }
}
