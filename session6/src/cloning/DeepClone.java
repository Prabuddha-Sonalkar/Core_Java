package cloning;

public class DeepClone {
	
	public static void main(String[] args) throws CloneNotSupportedException {
		
		Course1 c=new Course1("P","C","Y");
		Student1 s=new Student1(1,"PS",c);
		
		System.out.println(s);
		
		Student1 s1=(Student1)s.clone();
		
		System.out.println(s1);
		
		s.c.c2="Bio";

		System.out.println(s);
		System.out.println(s1.c.c2);
		
		
	}

}
