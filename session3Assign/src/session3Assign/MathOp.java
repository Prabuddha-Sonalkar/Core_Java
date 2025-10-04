package session3Assign;

public class MathOp {
	
	private int x;
	private int y;
	private int r;
	
	public MathOp(int x, int y)
	{
		this.x=x;
		this.y=y;
		
	}
	
	public int add()
	{
		r=x+y;
		return x;
	}
	
	public int Multi()
	{
		r=x*y;
		return x;
	}
	
	public int Pow()
	{
		r=x^y;
		return x;
	}
	
	public void display()
	{
		System.out.println("Result= "+r);
	}
	
	public static void main(String... args)
	{
		MathOp m=new MathOp(3,2);
		m.Pow();
		m.display();
		
	}
	

}
