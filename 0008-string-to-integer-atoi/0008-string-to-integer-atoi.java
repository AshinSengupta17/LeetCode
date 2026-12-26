class Solution {
    public int myAtoi(String s) {

        s = s.trim();

        if (s.length() == 0) {
            return 0;
        }

        int sign = 1;
        int i = 0;

        if (s.charAt(i) == '-') {
            sign = -1;
            i++;
        }
        else if (s.charAt(i) == '+') {
            sign = 1;
            i++;
        }

        long num = 0;

        for (; i < s.length(); i++) {

            if (!Character.isDigit(s.charAt(i))) {
                break;
            }

            int digit = Character.getNumericValue(s.charAt(i));

            num = num * 10 + digit;

            if (sign * num > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }

            if (sign * num < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
        }

        return (int)(sign * num);
    }
}