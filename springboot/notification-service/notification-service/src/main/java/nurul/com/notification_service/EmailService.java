package nurul.com.notification_service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import nurul.com.notification_service.model.OrderMessage;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public void sendOrderEmail(OrderMessage order) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(fromEmail); // kirim ke email sendiri
        message.setSubject("Order Baru #" + order.getId());
        message.setText(
            "Order baru masuk!\n\n" +
            "ID Order  : " + order.getId() + "\n" +
            "Produk ID : " + order.getProdukId() + "\n" +
            "Jumlah    : " + order.getJumlah() + "\n" +
            "Tanggal   : " + order.getTanggal() + "\n" +
            "Status    : " + order.getStatus() + "\n" +
            "Total     : " + order.getTotal()
        );
        mailSender.send(message);
        System.out.println("Email berhasil dikirim!");
    }
}