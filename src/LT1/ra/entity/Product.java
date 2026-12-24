package LT1.ra.entity;
import java.util.Scanner;

public class Product {
    private static int autoId = 0;

    private int productId;
    private String productName;
    private float price;
    private String category;
    private int quantity;

    public Product() {
        this.productId = ++autoId;
    }

    public Product(int productId, String productName, float price, String category, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.category = category;
        this.quantity = quantity;
        if (productId > autoId) {
            autoId = productId;
        }
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void inputData(Scanner scanner) {
        while (true) {
            System.out.print("Nhap ten san pham (10-50 ky tu): ");
            String name = scanner.nextLine().trim();
            if (name.length() >= 10 && name.length() <= 50) {
                this.productName = name;
                break;
            }
            System.out.println("Loi: Ten san pham phai tu 10 den 50 ky tu.");
        }

        while (true) {
            System.out.print("Nhap gia san pham (> 0): ");
            try {
                float parsedPrice = Float.parseFloat(scanner.nextLine().trim());
                if (parsedPrice > 0) {
                    this.price = parsedPrice;
                    break;
                }
                System.out.println("Loi: Gia san pham phai lon hon 0.");
            } catch (NumberFormatException e) {
                System.out.println("Loi: Gia san pham phai la so thuc hop le.");
            }
        }

        while (true) {
            System.out.print("Nhap loai san pham (toi da 200 ky tu): ");
            String cat = scanner.nextLine().trim();
            if (!cat.isEmpty() && cat.length() <= 200) {
                this.category = cat;
                break;
            }
            System.out.println("Loi: Loai san pham khong duoc rong va toi da 200 ky tu.");
        }

        while (true) {
            System.out.print("Nhap so luong ton kho (>= 0): ");
            try {
                int parsedQty = Integer.parseInt(scanner.nextLine().trim());
                if (parsedQty >= 0) {
                    this.quantity = parsedQty;
                    break;
                }
                System.out.println("Loi: So luong ton kho phai lon hon hoac bang 0.");
            } catch (NumberFormatException e) {
                System.out.println("Loi: So luong ton kho phai la so nguyen hop le.");
            }
        }
    }

    @Override
    public String toString() {
        return "ID: " + productId
                + " | Ten: " + productName
                + " | Gia: " + price
                + " | Loai: " + category
                + " | Ton kho: " + quantity;
    }
}