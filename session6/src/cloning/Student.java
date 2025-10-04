package cloning;

public class Student implements Cloneable {
	  
	int rollNo;
	String name;
	Course c;
	
	public Student(int rollNo, String name, Course c2) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.c=c2;
	}

	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", name=" + name + " "+ c+"]";
	}
	
	@Override 
	protected Object clone() throws CloneNotSupportedException{
		return super.clone();		
	}
	

		
		
	}
	


