package ua.dut.shop;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class OrderHistory {
    private final List<Order> orders = new ArrayList<>();

    public void add(Order order) {
        orders.add(order);
    }

    public void print() {
        if (orders.isEmpty()) {
            System.out.println("Історія замовлень порожня");
            return;
        }
        System.out.println("Історія замовлень (" + orders.size() + "):");
        for (Order o : orders) {
            System.out.println(o);
            System.out.println("-----");
        }
    }
}
