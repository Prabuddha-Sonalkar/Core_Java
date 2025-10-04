package cloning;

public class Student1 implements Cloneable {
	
	int rollNo;
	String name;
	Course1 c;
	
	public Student1(int rollNo, String name, Course1 c2) {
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
	    Student1 s=(Student1) super.clone();
	    s.c=(Course1) c.clone(); 
	    return s;
	}
	

		
		
	}
	


