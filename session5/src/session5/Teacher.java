package session5;

public class Teacher extends Person{

	private String sub;
	private int yr_of_exp;
	
	public void getData() {
		super.getData();
		System.out.println("Enter Subject Name");
		sub=sc.next();
		System.out.println("Enter year of experience");
		yr_of_exp=sc.nextInt();		
	}
	
	public void display()
	{
		super.display();
		System.out.println("Subject= "+sub);
		System.out.println("Year of experience= "+yr_of_exp);
	}
	
}
