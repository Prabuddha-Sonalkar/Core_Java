package session6;

public class Outer {
	
	private int no;
	
	public Outer() {
		no=10;
	}
	private class Inner{
		public int getNo() {return no;}
	}
	
	public void get() {
		Inner i=new Inner();
		System.out.println("No= "+i.getNo());
	}
	
	public static void main(String[] args) {
		Outer o=new Outer();
		o.get();
	}

}
