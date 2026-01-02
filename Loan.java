import java.util.Scanner;

public class Loan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double loan = sc.nextDouble();
        double rate = sc.nextDouble() / 100;
        int months = 12;

        double emi = (loan * rate) / months ;

        for (int i = 1; i <= months; i++) {
            double interest = loan * rate / 12;
            double principal = emi - interest;
            loan -= principal;

            System.out.println("Month " + i);
            System.out.println("Principal: " + principal);
            System.out.println("Interest: " + interest);
            System.out.println("Balance: " + loan);
            sc.close();
        }
    }
}

