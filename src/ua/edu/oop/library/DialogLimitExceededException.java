package ua.edu.oop.library;

/**
 * Виключення, яке генерується бібліотекою при спробі створити
 * більше максимально дозволеної кількості немодальних вікон (10).
 */
public class DialogLimitExceededException extends Exception {
    private final int maxLimit;

    public DialogLimitExceededException(int maxLimit) {
        super("Досягнуто ліміт одночасно відкритих немодальних діалогових вікон: " + maxLimit);
        this.maxLimit = maxLimit;
    }

    public int getMaxLimit() {
        return maxLimit;
    }
}