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

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public OrderResponse placeOrder(OrderRequest request) {
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new NotFoundException("Nie ma produktu " + request.productId()));

        BigDecimal total = calculateTotal(product, request.quantity());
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

    /** Cancels a NEW order and puts the items back in stock. */
    @Transactional
    public OrderResponse cancel(Long id) {
        Order order = find(id);
        if (order.getStatus() != OrderStatus.NEW) {
            throw new BusinessRuleException("Można anulować tylko nowe zamówienie");
        }
        Product product = productRepository.findById(order.getProductId())
                .orElseThrow(() -> new NotFoundException("Nie ma produktu " + order.getProductId()));
        product.setStock(product.getStock() + order.getQuantity());
        order.setStatus(OrderStatus.CANCELLED);
        return OrderResponse.from(order);
    }

    private boolean canChange(OrderStatus from, OrderStatus to) {
        return switch (from) {
            case NEW -> to == OrderStatus.PAID;
            case PAID -> false;
            case CANCELLED -> false;
        };
    }

    /** Price times quantity, 5% off from 10 items. */
    private BigDecimal calculateTotal(Product product, int quantity) {
        BigDecimal total = product.getPrice().multiply(BigDecimal.valueOf(quantity));
        if (quantity >= 10) {
            total = total.multiply(new BigDecimal("0.95"));
        }
        return total;
    }

    private Order find(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Nie ma zamówienia " + id));
    }
}
