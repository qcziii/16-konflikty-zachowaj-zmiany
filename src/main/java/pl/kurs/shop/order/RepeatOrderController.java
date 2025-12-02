package pl.kurs.shop.order;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RepeatOrderController {

    private final RepeatOrderService repeatOrderService;

    public RepeatOrderController(RepeatOrderService repeatOrderService) {
        this.repeatOrderService = repeatOrderService;
    }

    @PostMapping("/api/orders/{id}/repeat")
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse repeat(@PathVariable Long id) {
        return repeatOrderService.repeat(id);
    }
}
