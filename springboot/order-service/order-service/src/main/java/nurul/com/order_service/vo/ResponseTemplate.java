package nurul.com.order_service.vo;

import lombok.Data;
import nurul.com.order_service.model.Order;

@Data
public class ResponseTemplate {
    private Order order;
    private Produk produk;
}