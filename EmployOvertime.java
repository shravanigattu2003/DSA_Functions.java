import java.util.Scanner;

public class EmployOvertime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalOvertime = 0;

        for (int i = 1; i <= 30; i++) {
            int hours = sc.nextInt();
            if (hours > 8)
                totalOvertime += (hours - 8);
        }

        System.out.println("Overtime Hours: " + totalOvertime);
        System.out.println("Extra Salary: " + (totalOvertime * 150));
        sc.close();
    }
}

