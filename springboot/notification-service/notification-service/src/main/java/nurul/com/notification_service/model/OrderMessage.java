package nurul.com.notification_service.model;


import lombok.Data;

@Data
public class OrderMessage {
    private Long id;
    private Long produkId;
    private int jumlah;
    private String tanggal;
    private String status;
    private double total;
}
