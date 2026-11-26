package ua.dut.shop;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Catalog catalog = new Catalog();
        Cart cart = new Cart();
        OrderHistory history = new OrderHistory();

        while (true) {
            System.out.println("\nВиберіть опцію:");
            System.out.println("1 - Переглянути список товарів");
            System.out.println("2 - Додати товар до кошика");
            System.out.println("3 - Переглянути кошик");
            System.out.println("4 - Видалити товар з кошика");
            System.out.println("5 - Зробити замовлення");
            System.out.println("6 - Історія замовлень");
            System.out.println("7 - Пошук за назвою");
            System.out.println("8 - Пошук за категорією");
            System.out.println("0 - Вийти");

            if (!scanner.hasNextInt()) {
                System.out.println("Потрібно ввести число");
                scanner.nextLine();
                continue;
            }
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    for (Product p : catalog.getProducts()) {
                        System.out.println(p);
                    }
                    break;
                case 2: {
                    System.out.println("Введіть ID товару для додавання до кошика:");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    Product p = catalog.findById(id);
                    if (p != null) {
                        cart.addProduct(p);
                        System.out.println("Додано: " + p.getName());
                    } else {
                        System.out.println("Товар з таким ID не знайдено");
                    }
                    break;
                }
                case 3:
                    System.out.println(cart);
                    break;
                case 4: {
                    System.out.println("Введіть ID товару для видалення з кошика:");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    if (cart.removeProduct(id)) {
                        System.out.println("Товар видалено з кошика");
                    } else {
                        System.out.println("Такого товару в кошику немає");
                    }
                    break;
                }
                case 5:
                    if (cart.isEmpty()) {
                        System.out.println("Кошик порожній. Додайте товари перед оформленням замовлення.");
                    } else {
                        Order order = new Order(cart);
                        history.add(order);
                        System.out.println("Замовлення оформлено:");
                        System.out.println(order);
                        cart.clear();
                    }
                    break;
                case 6:
                    history.print();
                    break;
                case 7: {
                    System.out.println("Введіть назву або її частину:");
                    String text = scanner.nextLine();
                    printList(catalog.searchByName(text));
                    break;
                }
                case 8: {
                    System.out.println("Введіть категорію:");
                    String cat = scanner.nextLine();
                    printList(catalog.searchByCategory(cat));
                    break;
                }
                case 0:
                    System.out.println("Дякуємо, що використовували наш магазин!");
                    return;
                default:
                    System.out.println("Невідома опція. Спробуйте ще раз.");
            }
        }
    }

    private static void printList(List<Product> list) {
        if (list.isEmpty()) {
            System.out.println("Нічого не знайдено");
        } else {
            list.forEach(System.out::println);
        }
    }
}
