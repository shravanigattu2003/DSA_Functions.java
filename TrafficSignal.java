public class TrafficSignal {
    public static void main(String[] args) {
        for (int i = 1; i <= 50; i++) {
            if (i <= 20)
                System.out.println(i + " sec: Red");
            else if (i <= 25)
                System.out.println(i + " sec: Yellow");
            else
                System.out.println(i + " sec: Green");
        }
    }
}
