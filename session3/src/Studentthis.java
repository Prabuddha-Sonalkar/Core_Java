
public class Studentthis {

	private int rollNo;
	private String name;
	private float marks;
	
	
	public Studentthis(int rollNo,String name,float marks)
	{
		this.rollNo=rollNo;
		this.name=name;
		this.marks=marks;
	}
	
	public String toString()
	{
		return "Student=["+rollNo+" , "+name+" , "+marks+" , "+"]";
	}
	
	public static void main(String... args)
	{
		Studentthis s=new Studentthis(101,"PS",78.09f);
		System.out.println(s);
	}
}
