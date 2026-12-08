class practice {

    public static boolean checkstr(int number) {

        int sum = 0;
        int temp = number;

        while (temp != 0) {

            int digit = temp % 10;
            int fact = 1;

            // Calculate factorial of digit
            for (int i = 1; i <= digit; i++) {
                fact = fact * i;
            }

            // Add factorial to sum
            sum = sum + fact;

            // Remove last digit
            temp = temp / 10;
        }

        return sum == number;
    }

    public static void main(String[] args) {

        int number = 121;

        System.out.print(practice.checkstr(number));
    }
}