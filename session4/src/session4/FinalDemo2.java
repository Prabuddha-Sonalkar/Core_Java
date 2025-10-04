package session4;

public class FinalDemo2 extends FinalDemo{
	
	@Override
	public void getNo()
	{
		System.out.println("in get() of FinalDemo2");
	}
	
	public static void main(String... args)
	{
		FinalDemo d=new FinalDemo2();
		d.getNo();
		
	}

}
