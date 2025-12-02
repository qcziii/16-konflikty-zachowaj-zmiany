package pl.kurs.shop.product;

import pl.kurs.shop.common.PriceFormatter;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        String name,
        BigDecimal price,
        int stock,
        String priceLabel,
        boolean available
) {

    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStock(),
                PriceFormatter.format(product.getPrice()),
                product.getStock() > 0
        );
    }
}
