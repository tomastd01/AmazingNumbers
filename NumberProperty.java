package numbers;
import java.util.function.Predicate;

public enum NumberProperty {

    BUZZ("buzz", AmazingNumber::isBuzz),
    DUCK("duck", AmazingNumber::isDuck),
    PALINDROMIC("palindromic", AmazingNumber::isPalindromic),
    GAPFUL("gapful", AmazingNumber::isGapful),
    EVEN("even", AmazingNumber::isEven),
    ODD("odd", AmazingNumber::isOdd),
    SPY("spy", AmazingNumber::isSpy),
    SUNNY("sunny", AmazingNumber::isSunny),
    JUMPING("jumping", AmazingNumber::isJumping),
    HAPPY("happy", AmazingNumber::isHappy);

    private final String name;
    private final Predicate<AmazingNumber> check;

    NumberProperty(String name, Predicate<AmazingNumber> check) {
        this.name = name;
        this.check = check;
    }

    public boolean test(AmazingNumber number) {
        return check.test(number);
    }

    public String getName() {
        return name;
    }
}

