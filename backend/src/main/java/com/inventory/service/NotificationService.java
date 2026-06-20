package com.inventory.service;

import com.inventory.model.Product;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificationService {

    private final JavaMailSender mailSender;

    public NotificationService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendLowStockAlert(String toEmail, List<Product> lowStockProducts) throws MessagingException {
        if (lowStockProducts.isEmpty()) {
            return;
        }

        String subject = "Low Stock Alert: Inventory Needs Attention";
        String body = buildMessage(lowStockProducts);

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        helper.setTo(toEmail);
        helper.setSubject(subject);
        helper.setText(body, true);
        helper.setFrom("noreply@inventory-app.com");

        mailSender.send(message);
    }

    private String buildMessage(List<Product> products) {
        String rows = products.stream()
                .map(product -> String.format("<li>%s (%s) - Qty: %d, Threshold: %d</li>", product.getName(), product.getProductId(), product.getQuantity(), product.getMinStockThreshold()))
                .collect(Collectors.joining());
        return "<h3>Low stock alert</h3><p>The following products are below their minimum threshold:</p><ul>" + rows + "</ul>";
    }
}
