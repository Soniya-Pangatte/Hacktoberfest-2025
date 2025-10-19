public class HourglassPattern {
    public static void main(String[] args) {
        int n = 5; // size 

        // Upper half of hourglass
        for (int i = n; i >= 1; i--) {
            // Leading spaces
            for (int j = n; j > i; j--) {
                System.out.print(" ");
            }

            // Stars
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // Lower half of hourglass
        for (int i = 2; i <= n; i++) {
            // Leading spaces
            for (int j = n; j > i; j--) {
                System.out.print(" ");
            }

            // Stars
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
