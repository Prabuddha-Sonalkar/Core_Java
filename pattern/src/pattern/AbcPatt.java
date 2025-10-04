//package pattern;
//
//import java.util.Scanner;
//
//public class AbcPatt {
//
//	public static void main(String... args)
//	{
//		Scanner sc=new Scanner(System.in);
//		
//		System.out.println("Enter the size of row or col");
//		int n=sc.nextInt();
//		
//		if(n%2==0)
//		{
//			System.out.println("Enter valid odd no!!!");	
//		}else {
//		
//			for(int i=0;i<n;i++)
//			{
//				for(int j=0;j<n;j++)
//				{
//					if(j==0)
//						System.out.print("D");
//					else if(j==1 && (j!=0 || j!=(n-1)) )
//						System.out.print("C");
//					else if(j==2 && (j!=0 && j!=1) || ((j!=n-1) && (j!=n-2)) )
//						System.out.print("B");
//					else if(j==(n-1))
//						System.out.print("A");
//					else
//						System.out.print(" ");
//					
//						
//				}
//				System.out.println();
//			}
//			
//		sc.close();
//	}
//	
//	}
//}
//
package pattern;
public class AbcPatt {
    public static void main(String[] args) {
        char[] letters = {'D', 'C', 'B', 'A'};
        int n = letters.length;

        // Upper part
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(letters[j] + " ");
            }
            System.out.println();
        }

        // Lower part
        for (int i = n - 2; i >= 0; i--) {
            for (int j = 0; j <= i; j++) {
                System.out.print(letters[j] + " ");
            }
            System.out.println();
        }
    }
}
