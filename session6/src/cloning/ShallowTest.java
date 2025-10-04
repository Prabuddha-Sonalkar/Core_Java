package cloning;

public class ShallowTest {
	
	public static void main(String[] args) throws CloneNotSupportedException {
		
		Course c=new Course("P","C","Y");
		Student s=new Student(1,"PS",c);
		
		System.out.println(s);
		
		Student s1=(Student)s.clone();
		
		System.out.println(s1);
		
		s.c.c2="B";
		System.out.println(s1.c.c2);
		
		
	}

}
