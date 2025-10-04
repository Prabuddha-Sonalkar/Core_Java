package session5;

public class Teacher1 extends Person1{
	
	private String sub;
	private int yr_of_exp;

	public Teacher1(String fName, String lName, int age,
			String sub,int yr_of_exp ) {
		
		super(fName,lName,age);
		this.sub=sub;
		this.yr_of_exp=yr_of_exp;
	}
	
	public String toString()
	{
		return super.toString()+"Techer [Sub="+sub+", yr_of_exp="+yr_of_exp+"]";
	}

}
