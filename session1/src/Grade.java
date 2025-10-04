import java.util.*;
public class Grade {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter marks: ");
		int marks=sc.nextInt();
		
		if(marks>=75)
			System.out.println("Destinction");
		else if(marks>=65 && marks<75)
			System.out.println("First Class");
		else if(marks>=55 && marks<65)
			System.out.println("First Class");
		else if(marks>40 && marks<75)
			System.out.println("First Class");
		else
			System.out.println("FAIL ! ");
		
		sc.close();
		
		

	}

}
