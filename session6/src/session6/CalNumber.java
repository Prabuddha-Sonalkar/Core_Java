package session6;

public class CalNumber extends Factorial implements StaticCal,CompareCal{
	
	@Override
	public int add(int a,int b){ return  (a+b);}
	
	@Override
	public int sub(int a,int b){ return  (a-b);}
	
	@Override
	public int min(int a,int b){ return (a>b)? a:b; }

	

	@Override
	public int avg(int a, int b) {return (a+b)/2;}
}