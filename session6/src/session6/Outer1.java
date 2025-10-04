package session6;

public class Outer1 {
	
	private int no;
	
	public Outer1()
	{
		no=100;
	}
	public void get()
	{
		int n=1000;
	
	class Inner{
		int no=10;
		public int getNo() {
		return no;
		}	
	}
	Inner i =new Inner();
	System.out.println("No="+i.getNo());
	}
	public static void main(String[] args) {
		Outer1 o1=new Outer1();
		o1.get();
		
	}


}
