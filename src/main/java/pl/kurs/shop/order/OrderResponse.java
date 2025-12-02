package pl.kurs.shop.order;

import java.math.BigDecimal;

public record OrderResponse(
        Long id,
        Long productId,
        int quantity,
        BigDecimal total,
        OrderStatus status,
        String customerEmail
) {

    public static OrderResponse from(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getProductId(),
                order.getQuantity(),
                order.getTotal(),
                order.getStatus(),
                order.getCustomerEmail()
        );
    }
}
