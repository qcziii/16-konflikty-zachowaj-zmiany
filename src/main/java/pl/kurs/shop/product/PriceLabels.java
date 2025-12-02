package pl.kurs.shop.product;

import java.math.RoundingMode;

/**
 * Price label shown in the shop: the price plus a stock hint,
 * e.g. "149.00 zł (ostatnie sztuki)" or "89.50 zł (niedostępny)".
 */
public final class PriceLabels {

    static final int LOW_STOCK = 5;

    private PriceLabels() {
    }

    public static String of(Product product) {
        String price = product.getPrice().setScale(2, RoundingMode.HALF_UP).toPlainString() + " zł";
        if (product.getStock() == 0) {
            return price + " (niedostępny)";
        }
        if (product.getStock() <= LOW_STOCK) {
            return price + " (ostatnie sztuki)";
        }
        return price;
    }
}
