package session3Assign;

class Employee{
 static int count=0;
 static double totalSalary=0;
 int empNo;
 double salary;
 Employee(double sal){
  count++;
  empNo=count;
  salary=sal;
  totalSalary+=sal;
 }
 void display(){
  System.out.println("Emp No = "+empNo+" Salary = "+salary);
 }
 static void showTotals(){
  System.out.println("Total Employees = "+count);
  System.out.println("Total Salary = "+totalSalary);
 }
 public static void main(String args[]){
 Employee e1=new Employee(10000);
 Employee e2=new Employee(15000);
 e1.display();
 e2.display();
 Employee.showTotals();
 }
}
