package session5;

public class B {

	public B()
	{
		super();
		System.out.println("In default cons of B");
	}
	public B(int b)
	{
//		super();
		System.out.println("In Para cons of B");
	}
	
	public static void main(String[] args) {
		B b=new B();
		//B b1=new B(10);
	}
}
