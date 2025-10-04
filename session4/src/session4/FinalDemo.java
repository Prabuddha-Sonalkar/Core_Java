package session4;

public class FinalDemo {

	private  int NO;
	
	public FinalDemo()
	{
		NO=100;
	}
	
	public void getNo()
	{
		System.out.println("No= "+NO);
	}
	
	public static void main(String... args)
	{
		FinalDemo d=new FinalDemo();
		d=new FinalDemo();
//		System.out.println(d.getNo());
	}
}
