package pl.kurs.shop.order;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Order price rules. */
@Component
public class PriceCalculator {

    /** Price times quantity, 5% off from 10 items. Rounded to grosze. */
    public BigDecimal total(BigDecimal unitPrice, int quantity) {
        BigDecimal total = unitPrice.multiply(BigDecimal.valueOf(quantity));
        if (quantity >= 10) {
            total = total.multiply(new BigDecimal("0.95"));
        }
        return total.setScale(2, RoundingMode.HALF_UP);
    }
}
