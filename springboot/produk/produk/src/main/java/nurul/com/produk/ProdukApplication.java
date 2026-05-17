package nurul.com.produk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient // Menghubungkan service ini ke Eureka Server agar bisa ditemukan oleh order-service
public class ProdukApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProdukApplication.class, args);
    }

}