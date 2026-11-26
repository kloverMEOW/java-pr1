package ua.dut.shop;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Getter
public class Order {
    private static int counter = 1;

    private final int id;
    private final List<Product> products;
    private final double totalPrice;
    private final LocalDateTime createdAt;
    @Setter
    private String status;

    public Order(Cart cart) {
        this.id = counter++;
        this.products = new ArrayList<>(cart.getProducts());
        this.totalPrice = cart.getTotalPrice();
        this.createdAt = LocalDateTime.now();
        this.status = "Нове";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Замовлення №" + id + " від "
                + createdAt.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")) + ":\n");
        for (Product product : products) {
            sb.append("  ").append(product.getName()).append(" ").append(product.getPrice()).append("\n");
        }
        sb.append("Загальна вартість: ").append(String.format("%.2f", totalPrice)).append("\n");
        sb.append("Статус: ").append(status);
        return sb.toString();
    }
}
