import java.util.*;
public class ArmStrong {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter an no.");
		int n=sc.nextInt();
		
		int k=n;
		int sum=0;
		
		while(n!=0)
		{
			int i=n%10;
			sum+=i*i*i;
			n/=10;
		}
		if(sum==k)
			System.out.println("Armstrong");
		else
			System.out.println("Not Armstrong");
			
	    sc.close();
		

	}

}
