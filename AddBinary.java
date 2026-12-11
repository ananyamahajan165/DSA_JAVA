public class AddBinary {

    public static String addBinary(String a, String b) {

        if (a == null || b == null) {
            throw new IllegalArgumentException("Binary strings cannot be null");
        }
        if (!a.matches("[01]+") || !b.matches("[01]+")) {
            throw new IllegalArgumentException("Binary strings must contain only 0 and 1");
        }

        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        StringBuilder result = new StringBuilder();

        while (i >= 0 || j >= 0 || carry == 1) {

            int sum = carry;

            if (i >= 0) {
                sum += a.charAt(i) - '0';
                i--;
            }

            if (j >= 0) {
                sum += b.charAt(j) - '0';
                j--;
            }

            result.append(sum % 2);
            carry = sum / 2;
        }

        return result.reverse().toString();
    }

    public static void main(String[] args) {

        String a = "11";
        String b = "1";

        System.out.println(a + " + " + b + " = " + addBinary(a, b));
    }
}