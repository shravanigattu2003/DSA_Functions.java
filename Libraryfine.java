import java.util.Scanner;

public class Libraryfine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int totalFine = 0;

        for (int i = 1; i <= n; i++) {
            int days = sc.nextInt();
            int fine = 0;

            if (days <= 5)
                fine = days * 2;
            else if (days <= 10)
                fine = 5 * 2 + (days - 5) * 4;
            else
                fine = 5 * 2 + 5 * 4 + (days - 10) * 6;

            totalFine += fine;
        }

        System.out.println("Total Fine: ₹" + totalFine);
        sc.close();
    }
}

