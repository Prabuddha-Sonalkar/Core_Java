package cloning;

public class Course1 implements Cloneable{
	
	String c1;
	String c2;
	String c3;
	public Course1(String c1, String c2, String c3) {
		this.c1 = c1;
		this.c2 = c2;
		this.c3 = c3;
	}
	@Override
	public String toString() {
		return "Course [c1=" + c1 + ", c2=" + c2 + ", c3=" + c3 + "]";
	}
	
	protected Object clone() throws CloneNotSupportedException{
		return super.clone();
	}
	

}
