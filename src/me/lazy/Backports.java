package me.lazy;

/** Java 8 unsigned/join API backports used by the mod. */
public final class Backports {
    private Backports() {
    }

    public static long divideUnsigned(long dividend, long divisor) {
        if (divisor < 0) {
            return (dividend ^ Long.MIN_VALUE) < (divisor ^ Long.MIN_VALUE) ? 0L : 1L;
        }
        if (dividend >= 0) {
            return dividend / divisor;
        }
        long quotient = ((dividend >>> 1) / divisor) << 1;
        long remainder = dividend - (quotient * divisor);
        return quotient + ((remainder ^ Long.MIN_VALUE) < (divisor ^ Long.MIN_VALUE) ? 0L : 1L);
    }

    public static long remainderUnsigned(long dividend, long divisor) {
        if (divisor < 0) {
            return (dividend ^ Long.MIN_VALUE) < (divisor ^ Long.MIN_VALUE) ? dividend : dividend - divisor;
        }
        if (dividend >= 0) {
            return dividend % divisor;
        }
        long quotient = dividend - ((((dividend >>> 1) / divisor) << 1) * divisor);
        if ((quotient ^ Long.MIN_VALUE) < (divisor ^ Long.MIN_VALUE)) {
            divisor = 0;
        }
        return quotient - divisor;
    }

    public static long parseUnsignedLong(CharSequence s, int beginIndex, int endIndex, int radix) {
        int length = endIndex - beginIndex;
        if (length == 0) {
            throw new NumberFormatException("empty string");
        }
        if (radix < 2 || radix > 36) {
            throw new NumberFormatException("illegal radix: " + radix);
        }
        long radixLong = radix;
        long max = divideUnsigned(-1L, radixLong);
        int pos = (s.charAt(beginIndex) != '+' || length <= 1) ? beginIndex : beginIndex + 1;
        long result = 0;
        long limit = 0;
        while (pos < endIndex) {
            int digit = Character.digit(s.charAt(pos), radix);
            if (digit == -1) {
                throw new NumberFormatException(s.toString());
            }
            if (result < limit || result > max
                    || (result == max && digit > (int) remainderUnsigned(-1L, radixLong))) {
                throw new NumberFormatException("Too large for unsigned long: " + s);
            }
            result = (result * radixLong) + digit;
            pos++;
            limit = 0;
        }
        return result;
    }

    public static String join(CharSequence delimiter, Iterable<?> elements) {
        if (delimiter == null) {
            throw new NullPointerException("delimiter");
        }
        StringBuilder sb = new StringBuilder();
        java.util.Iterator<?> it = elements.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append(delimiter);
            }
        }
        return sb.toString();
    }
}
