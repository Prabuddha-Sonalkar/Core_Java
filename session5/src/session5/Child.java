package session5;

public class Child extends Parent{
	
	@Override
	public void get()
	{
		System.out.println("In a get of child class");
	}
	
	public int get(int a)
	{
		return 0;
	}
	
	public void m1()
	{
		System.out.println("m1() of child");
	}
	
	public static void set(Parent p)
	{
		
	}
	
	public static void main(String[] args) {
		
		Child c=new Child();
		c.get();
		
		Parent p=new Child();
		p.get();
		
		((Child)p).m1();
		
		Child.set(c);
		
	}

}
