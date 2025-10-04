package session5;
//
//import java.util.*;
//
//public class Stu_Test {
//
//	
//	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		
//		System.out.println("Enter no. of subjects");
//		int size=sc.nextInt();
//		
//		Student s[]=new Student[size];
//		
////		System.out.println("Enter Student details");
////		for(int i=0;i<s.length;i++)
////		{
////			System.out.println("Student"+(i+1)+": ");
////			System.out.println("Enter RollNo");
////			int rn=sc.nextInt();
////			System.out.println("Enter Name");
////			String nm=sc.next();
////			System.out.println("Enter Marks");
////			float mks=sc.nextFloat();
////			
////			for(Student j:s)
////			{
////				System.out.print(j+" ");
////			}
////			
////		}
//		int marks[]=new int[size];
//		float total = 0;
//		System.out.println("Enter Student Marks accordinly");
//		for(int i=0;i<s.length;i++)
//		{
////			percentage+=i/s.length;
//			 marks[i]=sc.nextInt();
//			
//		}
//		for(int i=0;i<s.length;i++)
//		{
//			total+=[];
//
//		}
//		
//		
//		
//		System.out.println("Percentage= "+total);
//		
//	}
//
//}

import java.util.*;

public class Stu_Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no. of subjects: ");
        int size = sc.nextInt();

        int marks[] = new int[size];
        float total = 0;

        System.out.println("Enter marks for " +size+ " subjects:");
        for (int i = 0; i < size; i++) {
            marks[i]= sc.nextInt();
            total += marks[i]; 
        }

        float percentage = (total*100)/500;
        System.out.println("Percentage = " + percentage + "%");

        sc.close();
    } 
}

