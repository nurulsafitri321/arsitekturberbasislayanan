package nurul.com.order_service.vo;

import lombok.Data;

@Data
public class Produk {
    private Long id;
    private String nama;
    private String satuan;
    private double harga;
}