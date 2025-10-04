
	public class Emp{
		private int empId;
		private String empName;
		private float empSalary;
	
	
	public Emp()
	{
		System.out.println("Default Cons Called");
	    empId=101;
		empName="PS";
		empSalary=80000;
	}
	
	public Emp(int i, String n , float s)
	{
		System.out.println("Para Cons Called");
		empId=i;
		empName=n;
		empSalary=s;
	     
	}
	public String toString() {
		return "Emp=[ id="+empId+"Name="+empName+"Salary="+empSalary+"]";
	}
	
	public static void main(String... args)
	{
		Emp e =new Emp();
		System.out.println(e);
		Emp e1=new Emp(222,"PS",67000);
	}
	
	}
