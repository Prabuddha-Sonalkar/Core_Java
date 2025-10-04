package pattern;

public class NoPatt{
    public static void main(String[] args) {
        int n = 3;  // maximum number in the middle row

        // Upper part
        for (int i = n; i >= 0; i--) {
            for (int j = i; j <= n; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

        // Lower part
        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
