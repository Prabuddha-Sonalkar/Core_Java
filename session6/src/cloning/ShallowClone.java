package cloning;

public class ShallowClone {
	
	int rollNo;
	String name;
	Course c;
	
	public ShallowClone(int rollNo, String name, Course c) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.c = c;
	}

	@Override
	public String toString() {
		return "ShallowClone [rollNo=" + rollNo + ", name=" + name + "]";
	}
	
	@Override
	protected Object clone() throws CloneNotSupportedException{
		return super.clone();
	}
	

}
