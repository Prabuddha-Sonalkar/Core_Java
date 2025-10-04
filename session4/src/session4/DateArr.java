package session4;

public class DateArr {
	
	private int dd,mm,yy;
	
	public DateArr(int dd,int mm, int yy)
	{
		this.dd=dd;
		this.mm=mm;
		this.yy=yy;
	}
	
	public String toString() {
		return "Date= ["+dd+" / "+mm+" / "+yy+"]";
	}
	
	public static void swapDates(DateArr[] d)
	{
		DateArr temp;
		temp=d[0];
		d[0]=d[1];
		d[1]=temp;
	}
	
	public static void main(String[] a)
	{
		DateArr[] d=new DateArr[2];
		DateArr d1=new DateArr(25,9,2025);
		DateArr d2=new DateArr(26,9,2025);
		d[0]=d1;
		d[1]=d2;
		System.out.println("Before Swapping");
		System.out.println("d[0]= "+d[0]);
		System.out.println("d[1]= "+d[1]);
		System.out.println("\n7After Swapping");
		DateArr.swapDates(d);
		System.out.println("d[0]= "+d[0]);
		System.out.println("d[1]= "+d[1]);
		
		
		
		
	}
	

}
