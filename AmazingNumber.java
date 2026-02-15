package numbers;

import java.util.ArrayList;
import java.util.List;

public class AmazingNumber {
    private final long number;
    private final String numberStr;

    public AmazingNumber(long number) {
        this.number = number;
        this.numberStr = String.valueOf(number);
    }

    public boolean isEven() {
        return number % 2 == 0;
    }

    public long getNumber() {
        return number;
    }

    public String getAsStr() {
        return numberStr;
    }

    public boolean isOdd() {
        return number % 2 != 0;
    }

    public boolean isBuzz() {
        return isDivisibleBy(7, number) || endsWith(7, number);
    }

    private boolean endsWith(int lastDigit, long number) {
        return number % 10 == lastDigit;
    }

    private boolean isDivisibleBy(int divisor, long number) {
        return number % divisor == 0;
    }

    public boolean isDuck() {
        return numberStr.contains("0");
    }

    public boolean isPalindromic() {
        return numberStr.contentEquals(new StringBuilder(numberStr).reverse());
    }

    public boolean isGapful() {
        if (numberStr.length() < 3) return false;

        int firstDigit = Character.getNumericValue(numberStr.charAt(0));
        int lastDigit = Character.getNumericValue(numberStr.charAt(numberStr.length() - 1));
        int gap = firstDigit * 10 + lastDigit;

        return number % gap == 0;
    }

    public boolean isSpy() {
        long sum = 0;
        long product = 1;
        for (char digit : String.valueOf(number).toCharArray()) {
            sum += Character.getNumericValue(digit);
            product *= Character.getNumericValue(digit);
        }
        return sum == product;
    }

    public boolean isSunny() {
        long sqrt = (long) Math.sqrt(number + 1);
        return Math.pow(sqrt, 2) == number + 1;
    }

    public boolean isJumping() {
        for (int i = 1; i < numberStr.length(); i++) {
            if (Math.abs(Character.getNumericValue(numberStr.charAt(i)) - Character.getNumericValue(numberStr.charAt(i - 1))) != 1) {
                return false;
            }
        }
        return true;
    }

    public boolean isHappy() {
        long n = number;
        List<Long> seen = new ArrayList<>();
        while(n > 1 && !seen.contains(n)) {
            seen.add(n);
            n = pdi(n);
        }
        return n == 1;
    }

    private long pdi(long n) {
        long total = 0;
        while (n > 0) {
            total += (long) Math.pow(n % 10, 2);
            n /= 10;
        }
        return total;
    }

    public List<String> getListOfProperties() {
        List<String> properties = new ArrayList<>();

        for (NumberProperty property : NumberProperty.values()) {
            if(property.test(this)) {
                properties.add(property.getName());
            }
        }
        return properties;
    }

    public boolean is(List<NumberProperty> included, List<NumberProperty> excluded) {
        for(NumberProperty property : included) {
           if(!property.test(this)) return false;
        }

        for(NumberProperty excludedProperty : excluded) {
            if(excludedProperty.test(this)) return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return """
                Properties of %d
                    Even: %b
                    Odd: %b
                    Buzz: %b
                    Duck: %b
                    Palindromic: %b
                    Gapful: %b
                    Spy: %b
                    Sunny: %b
                    Jumping: %b
                    Happy: %b
                """.formatted(number, isEven(), isOdd(),isBuzz(), isDuck(),
                isPalindromic(), isGapful(), isSpy(), isSunny(), isJumping(), isHappy());
    }
}
