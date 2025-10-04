package session7;

public class Excep1 {
	
	public static void main(String[] args) {
		int a,b,c=0;
		
		try {
			a=Integer.parseInt(args[0]);
			b=Integer.parseInt(args[1]);
			c=a/b;
			System.out.println("c="+c);
		}catch(ArithmeticException e){
			System.out.println("Denominator should be zero");
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Inter atleast 2 integers");
		}catch(Exception e){
			System.out.println("Exception!!");
		}
	}

}
