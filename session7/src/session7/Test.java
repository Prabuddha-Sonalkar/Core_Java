package session7;

public class Test {
	
	public static void main(String[] args) {
		A a=new A();
		
		double d=a.div(5, 2);
		
		
		if(d<11) {
			try {
				throw new UserExcep();
			}catch(UserExcep e) {
				System.out.println(e);
			}
		}
		System.out.println("d="+d);
	}

}
