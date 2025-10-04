
public class Emp {

	private int empId;
	private String empName;
	private static float empSal;
	private static int count;
	
	public Emp(int empId,String empName,float empSal)
	{
		this.empId=empId;
		this.empName=empName;
		this.empSal=empSal;
		count++;
		this.empSal+=empSal;
	}
	
	public String toString()
	{
		return "Emp=[ empId= "+empId+" , "+"empName= "+empName+"]";
	}
	
	public static int getCount()
	{
		return count;
	}
	
	public static float getSal()
	{
		return empSal;
	}
	
	static {
		System.out.println("Static block is called");
		count=10;
	}
	
	public static void main(String... args)
	{
		System.out.println("Main function is called");
		Emp e1=new Emp(111,"PS",9000.00f);
		Emp e2=new Emp(222,"SB",8000.00f);
		//Emp e3=new Emp(333,"DP",7000.00f);
		
		System.out.println("Total emp= "+Emp.getCount());
		System.out.println("Total Salary= "+Emp.getSal());
		
	}
}
