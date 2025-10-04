import java.util.Scanner;

public class SubjectPercentage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;

        System.out.println("Enter marks of 5 subjects (out of 100):");
        for (int i = 1; i <= 5; i++) {
            System.out.print("Subject " + i + ": ");
            sum += sc.nextInt();
        }

        double percentage = (sum / 500.0) * 100;
        System.out.println("Total Marks = " + sum);
        System.out.println("Percentage = " + percentage + "%");
    }
}
