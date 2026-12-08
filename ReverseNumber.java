
public class ReverseNumber {
    public static int reverse(int number) {
        int reversed = 0;

        while (number != 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }

        return reversed;
    }

    public static void main(String[] args) {
        int input = 12345;
        System.out.println("Original: " + input);
        System.out.println("Reversed: " + reverse(input)); // 54321
    }
}