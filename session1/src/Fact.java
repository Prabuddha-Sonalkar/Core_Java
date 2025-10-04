import java.util.Scanner;
public class Fact {
	
	public static void main(String [] args) {
   
	Scanner sc=new Scanner(System.in);
	int fact=1;
	System.out.println("Enter the no for factorial count: ");
    int n=sc.nextInt();
    
    for(int i=1;i<=n;i++)
    {
    	fact*=i;
    }
    System.out.println("factorial= "+fact);
	
	sc.close();
	}
}
