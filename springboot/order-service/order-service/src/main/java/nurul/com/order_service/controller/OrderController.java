package nurul.com.order_service.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import nurul.com.order_service.service.OrderService;
import nurul.com.order_service.vo.ResponseTemplate;
import nurul.com.order_service.model.Order;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // GET semua order
    @GetMapping
    public List<Order> getAll() {
        return orderService.getAll();
    }

    // POST buat order baru
    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        return orderService.createOrder(order);
    }

    // GET order by ID
    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable("id") Long id) {
        return orderService.getOrderById(id);
    }

    // GET order beserta detail produk
    @GetMapping("/produk/{id}")
    public List<ResponseTemplate> getOrderWithProduk(@PathVariable("id") Long id) {
        return orderService.getOrderWithProdukById(id);
    }

    // PUT update order
    @PutMapping("/{id}")
    public void updateOrder(
            @PathVariable("id") Long id,
            @RequestParam(required = false) Integer jumlah,
            @RequestParam(required = false) String tanggal,
            @RequestParam(required = false) String status) {
        orderService.update(id, jumlah, tanggal, status);
    }

    // DELETE order
    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable("id") Long id) {
        orderService.deleteOrder(id);
    }
}