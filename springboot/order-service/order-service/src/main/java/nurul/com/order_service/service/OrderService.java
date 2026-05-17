package nurul.com.order_service.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import jakarta.transaction.Transactional;
import nurul.com.order_service.model.Order;
import nurul.com.order_service.repository.OrderRepository;
import nurul.com.order_service.vo.Produk;
import nurul.com.order_service.vo.ResponseTemplate;

@Service
public class OrderService {

    @Autowired
    private DiscoveryClient discoveryClient;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private OrderPublisher orderPublisher;

    // GET semua order
    public List<Order> getAll() {
        return orderRepository.findAll();
    }

    // POST buat order baru + hitung total otomatis
    public Order createOrder(Order order) {
        // Ambil harga produk dari Produk Service
        List<ServiceInstance> instances = discoveryClient.getInstances("PRODUK");
        if (instances != null && !instances.isEmpty()) {
            ServiceInstance serviceInstance = instances.get(0);
            Produk produk = restTemplate.getForObject(
                serviceInstance.getUri() + "/api/produk/" + order.getProdukId(),
                Produk.class
            );
            // Hitung total = jumlah × harga
            if (produk != null) {
                order.setTotal(order.getJumlah() * produk.getHarga());
            }
        }

        // Simpan ke database
        Order savedOrder = orderRepository.save(order);

        // Kirim ke RabbitMQ
        orderPublisher.sendOrderToQueue(savedOrder);

        return savedOrder;
    }

    // GET order by ID
    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    // PUT update order
    @Transactional
    public void update(Long orderId, Integer jumlah, String tanggal, String status) {
        Order order = orderRepository.findById(orderId).orElseThrow(() ->
            new IllegalStateException("Order tidak ada")
        );

        if (jumlah != null) {
            order.setJumlah(jumlah);
        }

        if (tanggal != null && tanggal.length() > 0
                && !Objects.equals(order.getTanggal(), tanggal)) {
            order.setTanggal(tanggal);
        }

        if (status != null) {
            order.setStatus(status);
        }
    }

    // DELETE order
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

    // GET order beserta detail produk
    public List<ResponseTemplate> getOrderWithProdukById(Long id) {
        List<ResponseTemplate> responseList = new ArrayList<>();
        Order order = getOrderById(id);

        List<ServiceInstance> instances = discoveryClient.getInstances("PRODUK");
        if (instances != null && !instances.isEmpty()) {
            ServiceInstance serviceInstance = instances.get(0);

            Produk produk = restTemplate.getForObject(
                serviceInstance.getUri() + "/api/produk/" + order.getProdukId(),
                Produk.class
            );

            ResponseTemplate vo = new ResponseTemplate();
            vo.setOrder(order);
            vo.setProduk(produk);

            responseList.add(vo);
        }

        return responseList;
    }
}