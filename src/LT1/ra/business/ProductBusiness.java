package LT1.ra.business;
import LT1.ra.entity.Product;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ProductBusiness {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Scanner scanner) {
        Product product = new Product();
        product.inputData(scanner);

        while (isDuplicateName(product.getProductName(), -1)) {
            System.out.println("Loi: Ten san pham da ton tai! Vui long nhap ten khac.");
            System.out.print("Nhap ten san pham moi (10-50 ky tu): ");
            String newName = scanner.nextLine().trim();
            if (newName.length() >= 10 && newName.length() <= 50) {
                product.setProductName(newName);
            } else {
                System.out.println("Loi: Ten san pham phai tu 10 den 50 ky tu.");
            }
        }

        products.add(product);
        System.out.println("Da them san pham thanh cong (ID: " + product.getProductId() + ").");
    }

    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sach san pham dang rong.");
            return;
        }
        System.out.println("--- Danh sach san pham ---");
        for (Product product : products) {
            System.out.println(product);
        }
    }

    public void updateProductById(Scanner scanner) {
        int id = readInt(scanner, "Nhap ma san pham can cap nhat: ");
        Product target = findById(id);
        if (target == null) {
            System.out.println("Khong tim thay san pham co ma: " + id);
            return;
        }

        while (true) {
            System.out.print("Nhap ten moi (10-50 ky tu): ");
            String newName = scanner.nextLine().trim();
            if (newName.length() < 10 || newName.length() > 50) {
                System.out.println("Loi: Ten san pham phai tu 10 den 50 ky tu.");
                continue;
            }
            if (isDuplicateName(newName, target.getProductId())) {
                System.out.println("Loi: Ten san pham da ton tai.");
                continue;
            }
            target.setProductName(newName);
            break;
        }

        while (true) {
            System.out.print("Nhap gia moi (> 0): ");
            try {
                float newPrice = Float.parseFloat(scanner.nextLine().trim());
                if (newPrice > 0) {
                    target.setPrice(newPrice);
                    break;
                }
                System.out.println("Loi: Gia san pham phai lon hon 0.");
            } catch (NumberFormatException e) {
                System.out.println("Loi: Gia san pham phai la so thuc hop le.");
            }
        }

        while (true) {
            System.out.print("Nhap loai san pham moi (toi da 200 ky tu): ");
            String newCategory = scanner.nextLine().trim();
            if (!newCategory.isEmpty() && newCategory.length() <= 200) {
                target.setCategory(newCategory);
                break;
            }
            System.out.println("Loi: Loai san pham khong duoc rong va toi da 200 ky tu.");
        }

        while (true) {
            System.out.print("Nhap so luong ton kho moi (>= 0): ");
            try {
                int newQty = Integer.parseInt(scanner.nextLine().trim());
                if (newQty >= 0) {
                    target.setQuantity(newQty);
                    break;
                }
                System.out.println("Loi: So luong ton kho phai lon hon hoac bang 0.");
            } catch (NumberFormatException e) {
                System.out.println("Loi: So luong ton kho phai la so nguyen hop le.");
            }
        }

        System.out.println("Cap nhat san pham thanh cong.");
    }

    public void deleteProductById(Scanner scanner) {
        int id = readInt(scanner, "Nhap ma san pham can xoa: ");
        Product target = findById(id);
        if (target == null) {
            System.out.println("Khong tim thay san pham co ma: " + id);
            return;
        }
        products.remove(target);
        System.out.println("Da xoa san pham co ma: " + id);
    }

    public void searchByName(Scanner scanner) {
        System.out.print("Nhap tu khoa ten san pham: ");
        String keyword = scanner.nextLine().trim().toLowerCase();

        List<Product> matched = products.stream()
                .filter(p -> p.getProductName() != null
                        && p.getProductName().toLowerCase().contains(keyword))
                .collect(Collectors.toList());

        if (matched.isEmpty()) {
            System.out.println("Khong tim thay san pham nao phu hop.");
            return;
        }
        System.out.println("--- Ket qua tim kiem (" + matched.size() + ") ---");
        matched.forEach(System.out::println);
    }

    public void sortByPriceAsc() {
        products.sort(Comparator.comparingDouble(Product::getPrice));
        System.out.println("Da sap xep danh sach theo gia tang dan.");
    }

    public void sortByQuantityDesc() {
        products.sort(Comparator.comparingInt(Product::getQuantity).reversed());
        System.out.println("Da sap xep danh sach theo so luong giam dan.");
    }

    private Product findById(int id) {
        for (Product product : products) {
            if (product.getProductId() == id) {
                return product;
            }
        }
        return null;
    }

    private boolean isDuplicateName(String name, int excludeId) {
        for (Product product : products) {
            if (product.getProductId() != excludeId
                    && product.getProductName() != null
                    && product.getProductName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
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

