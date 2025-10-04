import java.util.*;

public class DemoSwitch {
   public static void main(String args[]) {
       Scanner sc = new Scanner(System.in);

       int a, b, c = 0;
       char ans;

       do {
           System.out.println("a. Addition\t b. Subtraction\t c. Multiplication\t d. Division\t e. Exit");
           System.out.println("Enter the choice (a–e):");

           char ch = sc.next().charAt(0);

           
           if (ch < 'a' || ch > 'e') {
               System.out.println("Please enter a valid choice between a to e only!");
           } else {
               switch (ch) {
                   case 'a':
                	   
                       System.out.println("Enter two numbers...");
                       a =sc.nextInt();
                       b =sc.nextInt();
                       c =a + b;
                       System.out.println("Result: " + c);
                       break;

                   case 'b':
                       System.out.println("Enter two numbers...");
                        a = sc.nextInt();
                       b =sc.nextInt();
                       c = a - b;
                       System.out.println("Result: " + c);
                       break;

                       
                   case 'c':
                       System.out.println("Enter two numbers...");
                       a = sc.nextInt();
                        b = sc.nextInt();
                       c = a * b;
                       System.out.println("Result: " + c);
                       break;

                   case 'd':
                       System.out.println("Enter two numbers...");
                       a = sc.nextInt();
                       b = sc.nextInt();
                       if (b == 0) {
                           System.out.println("Error: Division by zero not allowed!");
                       } else {
                           c = a / b;
                           System.out.println("Result: " + c);
                       }
                       break;

                   case 'e':
                       System.out.println("Exiting program...");
                       System.exit(0);
                       break;
               }
           }

           System.out.println("Do you want to continue (Y/N)?");
           ans = sc.next().charAt(0);

       } while (ans != 'N' && ans != 'n');
   }
}
