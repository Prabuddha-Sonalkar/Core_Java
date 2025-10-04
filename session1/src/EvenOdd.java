import java.util.*;
public class EvenOdd {

	public static void main(String[] args) {
		
    Scanner sc=new Scanner(System.in);
    
    System.out.println("Enter no to check even or odd");
    int n=sc.nextInt();
    
    if(n%2==0)
    	System.out.println("Entered no is even");
    else
    	System.out.println("Entered no is odd");
  
    sc.close();
    
	}

}
