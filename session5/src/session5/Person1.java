package session5;

public class Person1 {

	private String fName;
	private String lName;
	private int age;
	
	public Person1(String fName,String lName,int age)
	{
		this.fName=fName;
		this.lName=lName;
		this.age=age;
	}
	
	public String toString()
	{
		return "Person= [FirstName="+fName+ ", LastName="+lName+" , "
				+ "Age="+age+"]";
	}
}
