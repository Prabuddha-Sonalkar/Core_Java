package session6;

public class GC_Demo {
	
	protected void finalize()
	{
		System.out.println("Object garbage collected");
	}
	
	public static void main(String[] args) {
		
		GC_Demo g1=new GC_Demo();
		GC_Demo g2=new GC_Demo();
		GC_Demo g3=new GC_Demo();
		
		g1=null;
		g2=null;
		g3=null;
		System.gc();
	}

}
