//Containment
package session4;

public class Employee {

	private int empId;
	private String empName;
	private DateArr dt_of_joining;

	
	public Employee(int empId,String empName,DateArr dt_of_joining)
	{
		this.empId=empId;
		this.empName=empName;
		this.dt_of_joining=dt_of_joining;
	}
	
	public String toString()
	{
		return "Emp=[ empId= "+empId+" , "+"empName= "+empName+" , "+"dt_of_joining= "+dt_of_joining+"]";
	}
	
	public static void main(String[] pts)
	{
		Employee e=new Employee(101,"PS",new DateArr(28,10,2024));
		System.out.println(e);
		
	}
}
