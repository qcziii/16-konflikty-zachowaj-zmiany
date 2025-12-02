package pl.kurs.shop.common;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Formats prices for display, with a decimal comma, e.g. "19,99 zł". */
public final class PriceFormatter {

    private PriceFormatter() {
    }

    public static String format(BigDecimal price) {
        return price.setScale(2, RoundingMode.HALF_UP).toPlainString().replace('.', ',') + " zł";
    }
}
