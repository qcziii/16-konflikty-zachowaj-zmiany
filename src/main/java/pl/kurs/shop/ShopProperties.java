package pl.kurs.shop;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.math.BigDecimal;

/** Shop settings from application.yml (prefix "shop"). */
@ConfigurationProperties("shop")
public record ShopProperties(
        String currency,
        BigDecimal minOrderValue
) {
}
