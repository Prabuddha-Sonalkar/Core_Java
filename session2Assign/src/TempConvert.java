import java.util.Scanner;

public class TempConvert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double f = sc.nextDouble();

        double c = 5 * (f - 32) / 9;
        System.out.println("Temperature in Celsius = " + c);
    }
}
