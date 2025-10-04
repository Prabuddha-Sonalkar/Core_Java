import java.util.Scanner;

public class SubjectPercentage{
 public static void main(String args[]){
	 
Scanner sc = new Scanner(System.in);
 int sum=0;
 
 System.out.println("Enter marks of 5 subjects:");
 for(int i=1;i<=5;i++){
  int m=sc.nextInt();
  sum=sum+m;
 }
 double per=sum/5.0;
 System.out.println("Total = "+sum);
 System.out.println("Percentage = "+per);
 }
}
