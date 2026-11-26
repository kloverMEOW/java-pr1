package ua.dut.shop;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Catalog {
    private final List<Category> categories = new ArrayList<>();
    private final List<Product> products = new ArrayList<>();

    public Catalog() {
        Category electronics = new Category(1, "Електроніка");
        Category smartphones = new Category(2, "Смартфони");
        Category accessories = new Category(3, "Аксесуари");
        categories.add(electronics);
        categories.add(smartphones);
        categories.add(accessories);

        products.add(new Product(1, "Ноутбук", 19999.99, "Високопродуктивний ноутбук для роботи та ігор", electronics));
        products.add(new Product(2, "Смартфон", 12999.50, "Смартфон з великим екраном", smartphones));
        products.add(new Product(3, "Навушники", 2499.00, "Бездротові навушники з шумозаглушенням", accessories));
        products.add(new Product(4, "Монітор", 7499.00, "27 дюймів, IPS", electronics));
        products.add(new Product(5, "Чохол для смартфона", 399.00, "Силіконовий чохол", accessories));
    }

    public Product findById(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public List<Product> searchByName(String text) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getName().toLowerCase().contains(text.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

    public List<Product> searchByCategory(String categoryName) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getCategory().getName().equalsIgnoreCase(categoryName)) {
                result.add(p);
            }
        }
        return result;
    }
}
