package LT3.ra.business;

import LT3.ra.entity.Order;
import LT3.ra.entity.OrderStatus;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class OrderBusiness {
    private final List<Order> orders = new ArrayList<>();

    public void addOrder(Scanner scanner) {
        Order order = new Order();
        order.inputData(scanner);
        orders.add(order);
        System.out.println("Da them don hang thanh cong (ID: " + order.getOrderId() + ", PENDING).");
    }

    public void displaySortedByAmountDesc() {
        if (orders.isEmpty()) {
            System.out.println("Danh sach don hang dang rong.");
            return;
        }
        System.out.println("--- Danh sach don hang (gia tri giam dan) ---");
        orders.stream()
                .sorted(Comparator.comparing(Order::getOrderAmount).reversed())
                .forEach(System.out::println);
    }

    public void updateOrderStatus(Scanner scanner) {
        int id = readInt(scanner, "Nhap ma don hang can cap nhat trang thai: ");
        Optional<Order> found = findById(id);
        if (found.isEmpty()) {
            System.out.println("Khong tim thay don hang co ma: " + id);
            return;
        }

        Order order = found.get();
        OrderStatus current = order.getStatus();
        System.out.println("Trang thai hien tai: " + current);

        if (current == OrderStatus.PENDING) {
            order.setStatus(OrderStatus.SHIPPED);
            System.out.println("Da cap nhat trang thai: PENDING -> SHIPPED.");
        } else if (current == OrderStatus.SHIPPED) {
            order.setStatus(OrderStatus.DELIVERED);
            System.out.println("Da cap nhat trang thai: SHIPPED -> DELIVERED.");
        } else {
            System.out.println("Don hang da DELIVERED, khong the chuyen trang thai tiep.");
        }
    }

    public void deleteOrderById(Scanner scanner) {
        int id = readInt(scanner, "Nhap ma don hang can xoa: ");
        Optional<Order> found = findById(id);
        if (found.isEmpty()) {
            System.out.println("Khong tim thay don hang co ma: " + id);
            return;
        }

        Order order = found.get();
        if (order.getStatus() != OrderStatus.PENDING) {
            System.out.println("Chi duoc xoa don hang khi trang thai la PENDING (hien tai: " + order.getStatus() + ").");
            return;
        }

        orders.remove(order);
        System.out.println("Da xoa don hang co ma: " + id);
    }

    public void searchByCustomerName(Scanner scanner) {
        System.out.print("Nhap ten khach hang can tim: ");
        String keyword = scanner.nextLine().trim().toLowerCase();

        List<Order> results = orders.stream()
                .filter(o -> o.getCustomerName() != null
                        && o.getCustomerName().toLowerCase().contains(keyword))
                .collect(Collectors.toList());

        if (results.isEmpty()) {
            System.out.println("Khong tim thay don hang nao cho khach hang: " + keyword);
            return;
        }
        System.out.println("--- Ket qua tim kiem (" + results.size() + ") ---");
        results.forEach(System.out::println);
    }

    public void showTotalOrders() {
        System.out.println("Tong so don hang: " + orders.size());
    }

    public void showDeliveredRevenue() {
        double revenue = orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .mapToDouble(Order::getOrderAmount)
                .sum();
        System.out.println("Tong doanh thu don hang DELIVERED: " + revenue);
    }

    public void showCountByStatus() {
        Map<OrderStatus, Long> grouped = orders.stream()
                .collect(Collectors.groupingBy(Order::getStatus, Collectors.counting()));

        Map<OrderStatus, Long> result = new EnumMap<>(OrderStatus.class);
        for (OrderStatus st : OrderStatus.values()) {
            result.put(st, grouped.getOrDefault(st, 0L));
        }

        System.out.println("--- So luong don hang theo trang thai ---");
        result.forEach((status, count) -> System.out.println(status + ": " + count));
    }

    public void showMaxOrder() {
        Optional<Order> maxOrder = orders.stream()
                .max(Comparator.comparing(Order::getOrderAmount));

        maxOrder.ifPresentOrElse(
                o -> System.out.println("Don hang co gia tri lon nhat: " + o),
                () -> System.out.println("Danh sach don hang dang rong.")
        );
    }

    private Optional<Order> findById(int id) {
        return orders.stream()
                .filter(o -> o.getOrderId() == id)
                .findFirst();
    }

    private int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so nguyen hop le.");
            }
        }
    }
}