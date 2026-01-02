import java.util.Scanner;

public class Tolltax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int car = 0, bike = 0, truck = 0;
        int total = 0;

        for (int i = 1; i <= n; i++) {
            String type = sc.next();
            if (type.equals("Car")) {
                car++; total += 100;
            } else if (type.equals("Bike")) {
                bike++; total += 50;
            } else if (type.equals("Truck")) {
                truck++; total += 200;
            }
        }

        System.out.println("Total Revenue: ₹" + total);
        System.out.println("Cars: " + car);
        System.out.println("Bikes: " + bike);
        System.out.println("Trucks: " + truck);
        System.out.println("Highest Paying: Truck");
        sc.close();
    }
}
