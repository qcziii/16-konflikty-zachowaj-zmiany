package pl.kurs.shop.common;

/** A business rule was broken (e.g. not enough items in stock). Mapped to 409. */
public class BusinessRuleException extends RuntimeException {

    public BusinessRuleException(String message) {
        super(message);
    }
}
