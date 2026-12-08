class secondlargest {
    public static int secondhighestdigit(int number) {
        int max = -1;
        int sm = -1;

        while (number != 0) {
            int digit = number % 10;

            if (digit > max) {
                sm = max;       // old max becomes second max
                max = digit;    // new max
            }
            else if (digit > sm && digit != max) {
                sm = digit;
            }

            number = number / 10;
        }

        return sm;
    }

    public static void main(String[] args) {
        int number = 123456;

        int ans = secondlargest.secondhighestdigit(number);

        System.out.println(ans);
    }
}