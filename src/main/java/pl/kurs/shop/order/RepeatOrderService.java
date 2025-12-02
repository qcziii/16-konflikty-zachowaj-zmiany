package pl.kurs.shop.order;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.kurs.shop.common.NotFoundException;

/** Places a new order with the same product and quantity as an existing one. */
@Service
public class RepeatOrderService {

    private final OrderRepository orderRepository;
    private final OrderService orderService;

    public RepeatOrderService(OrderRepository orderRepository, OrderService orderService) {
        this.orderRepository = orderRepository;
        this.orderService = orderService;
    }

    @Transactional
    public OrderResponse repeat(Long orderId) {
        Order original = orderRepository.findById(orderId)
                .orElseThrow(() -> new NotFoundException("Nie ma zamówienia " + orderId));
        return orderService.placeOrder(new OrderRequest(original.getProductId(), original.getQuantity()));
    }
}
