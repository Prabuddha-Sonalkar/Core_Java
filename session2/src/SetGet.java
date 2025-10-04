
public class SetGet {
   private int dd,mm,yy;
   
   private byte by;
   private boolean b;
   private char ch;
   private short sh;
   private long lg;
   private float f;
   private double d;
   
   public void setDd(int d)
   {
	   dd=d;
   }
   public int getDb()
   {
	   return dd;
   }
   public static void main(String... arg)
   {
	   SetGet d=new SetGet();
	   d.setDd(23);
	   System.out.println("Day= "+d.getDb());
	   
	   System.out.println(d.mm);
	   
	   System.out.println(d.by);
	   System.out.println(d.b);
	   System.out.println("char="+d.ch);
	   System.out.println(d.sh);
	   System.out.println(d.lg);
	   System.out.println(d.f);
	   System.out.println(d.d);
	   
//	   System.out.println(Integer.BYTES);
	   
	   
	   
   }
   
   
}
