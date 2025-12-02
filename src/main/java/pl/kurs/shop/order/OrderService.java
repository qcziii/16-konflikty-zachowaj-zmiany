package pl.kurs.shop.order;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.kurs.shop.common.BusinessRuleException;
import pl.kurs.shop.common.NotFoundException;
import pl.kurs.shop.product.Product;
import pl.kurs.shop.product.ProductRepository;

import java.math.BigDecimal;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final PriceCalculator priceCalculator;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository,
                        PriceCalculator priceCalculator) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.priceCalculator = priceCalculator;
    }

    @Transactional
    public OrderResponse placeOrder(OrderRequest request) {
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new NotFoundException("Nie ma produktu " + request.productId()));

        BigDecimal total = priceCalculator.total(product.getPrice(), request.quantity());
        product.setStock(product.getStock() - request.quantity());
        Order order = orderRepository.save(new Order(product.getId(), request.quantity(), total));
        return OrderResponse.from(order);
    }

    @Transactional(readOnly = true)
    public OrderResponse get(Long id) {
        return OrderResponse.from(find(id));
    }

    @Transactional
    public OrderResponse changeStatus(Long id, OrderStatus newStatus) {
        Order order = find(id);
        if (!canChange(order.getStatus(), newStatus)) {
            throw new BusinessRuleException("Nie można zmienić statusu z " + order.getStatus() + " na " + newStatus);
        }
        order.setStatus(newStatus);
        return OrderResponse.from(order);
    }

    private boolean canChange(OrderStatus from, OrderStatus to) {
        return switch (from) {
            case NEW -> to == OrderStatus.PAID;
            case PAID -> false;
        };
    }

    private Order find(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Nie ma zamówienia " + id));
    }
}
