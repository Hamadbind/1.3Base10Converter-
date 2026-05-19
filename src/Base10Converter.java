public class Base10Converter {

    public static int charToInteger(char digit) {
        return digit - '0';
    }

    public static int arrayToInteger(char[] digits, int base, boolean bigEndian) {
        int result = 0;
        int length = digits.length;
        for (int i = 0; i < length; i++) {
            int digit = charToInteger(digits[i]);
            int power = bigEndian ? length - 1 - i : i;
            result += digit * (int) Math.pow(base, power);
        }
        return result;
    }

    public static char integerToChar(int digit) {
        return (char) (digit + '0');
    }

    public static double log(double value, int base) {
        return Math.log10(value) / Math.log10(base);
    }

    public static char[] integerToArray(int number, int base, boolean bigEndian) {
        int length = (int) (log(number, base) + 1);
        char[] result = new char[length];
        int temp = number;
        for (int i = 0; i < length; i++) {
            int remainder = temp % base;
            temp = temp / base;
            if (bigEndian) {
                result[length - 1 - i] = integerToChar(remainder);
            } else {
                result[i] = integerToChar(remainder);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // Quick manual test run
        System.out.println("charToInteger('5') = " + charToInteger('5'));
        System.out.println("charToInteger('0') = " + charToInteger('0'));

        char[] digits = {'5', '4', '6', '7'};
        System.out.println("arrayToInteger base10 big = " + arrayToInteger(digits, 10, true));
        System.out.println("arrayToInteger base10 little = " + arrayToInteger(digits, 10, false));
        System.out.println("arrayToInteger base8 big = " + arrayToInteger(digits, 8, true));

        char[] bin = {'1', '0', '1', '1'};
        System.out.println("arrayToInteger base2 big = " + arrayToInteger(bin, 2, true));

        System.out.println("integerToChar(5) = " + integerToChar(5));
        System.out.println("log(1024, 2) = " + log(1024, 2));

        char[] result = integerToArray(5467, 10, true);
        System.out.print("integerToArray(5467, 10, true) = ");
        for (char c : result) System.out.print(c);
        System.out.println();
    }
}