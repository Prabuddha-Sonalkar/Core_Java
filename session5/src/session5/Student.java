package session5;

public class Student {
	
	private int rollNo;
	private String name;
	private float marks[];
	
	public Student(int rollNo, String name , float... marks)
	{
		this.rollNo=rollNo;
		this.name=name;
		this.marks=marks;
	}
	
	public Student(int... marks)
	{}
	
	public String toString()
	{
		return "Student= [RollNo= "+rollNo+" ,Name= "+name+" "
				+ ",Marks= "+marks+"]";
	}

}
