public class LargestDigit {

    static int largestDigit(int num) {
        int max = 0;

        while (num > 0) {
            int digit = num % 10;
            if (digit > max)
                max = digit;
            num /= 10;
        }
        return max;
    }

    public static void main(String[] args) {
        int number = 50;
        int result = largestDigit(number);

        System.out.println("Largest digit: " + result);
    }
}
