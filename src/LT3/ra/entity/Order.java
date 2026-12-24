package LT3.ra.entity;

import java.util.Scanner;

public class Order {
    private static int autoId = 0;

    private int orderId;
    private String customerName;
    private String phoneNumber;
    private String address;
    private float orderAmount;
    private OrderStatus status;

    public Order() {
        this.orderId = ++autoId;
        this.status = OrderStatus.PENDING;
    }

    public Order(int orderId, String customerName, String phoneNumber,
                 String address, float orderAmount, OrderStatus status) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.orderAmount = orderAmount;
        this.status = (status != null) ? status : OrderStatus.PENDING;
        if (orderId > autoId) {
            autoId = orderId;
        }
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public float getOrderAmount() {
        return orderAmount;
    }

    public void setOrderAmount(float orderAmount) {
        this.orderAmount = orderAmount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void inputData(Scanner scanner) {
        while (true) {
            System.out.print("Nhap ten khach hang (6-100 ky tu): ");
            String name = scanner.nextLine().trim();
            if (name.length() >= 6 && name.length() <= 100) {
                this.customerName = name;
                break;
            }
            System.out.println("Loi: Ten khach hang phai tu 6 den 100 ky tu.");
        }

        while (true) {
            System.out.print("Nhap SDT di dong VN (VD: 0912345678): ");
            String phone = scanner.nextLine().trim();
            if (phone.matches("^(03|05|07|08|09)\\d{8}$")) {
                this.phoneNumber = phone;
                break;
            }
            System.out.println("Loi: SDT khong dung dinh dang di dong Viet Nam.");
        }

        while (true) {
            System.out.print("Nhap dia chi giao hang: ");
            String addr = scanner.nextLine().trim();
            if (!addr.isEmpty()) {
                this.address = addr;
                break;
            }
            System.out.println("Loi: Dia chi giao hang bat buoc nhap.");
        }

        while (true) {
            System.out.print("Nhap gia tri don hang (> 0): ");
            try {
                float amount = Float.parseFloat(scanner.nextLine().trim());
                if (amount > 0) {
                    this.orderAmount = amount;
                    break;
                }
                System.out.println("Loi: Gia tri don hang phai lon hon 0.");
            } catch (NumberFormatException e) {
                System.out.println("Loi: Gia tri don hang phai la so thuc hop le.");
            }
        }

        this.status = OrderStatus.PENDING;
    }

    @Override
    public String toString() {
        return "ID: " + orderId
                + " | Khach: " + customerName
                + " | SDT: " + phoneNumber
                + " | Dia chi: " + address
                + " | Gia tri: " + orderAmount
                + " | Trang thai: " + status;
    }
}