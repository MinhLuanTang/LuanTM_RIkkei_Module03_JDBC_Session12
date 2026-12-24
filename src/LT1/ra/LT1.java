package LT1.ra;

import LT1.ra.business.ProductBusiness;

import java.util.Scanner;

public class LT1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProductBusiness business = new ProductBusiness();
        int choice = 0;

        while (choice != 8) {
            System.out.println("*********************QUẢN LÝ SẢN PHẨM********************");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Danh sách sản phẩm");
            System.out.println("3. Cập nhật sản phẩm theo mã sản phẩm");
            System.out.println("4. Xóa sản phẩm theo mã sản phẩm");
            System.out.println("5. Tìm kiếm sản phẩm theo tên");
            System.out.println("6. Sắp xếp sản phẩm theo giá tăng dần");
            System.out.println("7. Sắp xếp sản phẩm theo số lượng giảm dần");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so nguyen tu 1 den 8.");
                continue;
            }

            switch (choice) {
                case 1:
                    business.addProduct(scanner);
                    break;
                case 2:
                    business.displayProducts();
                    break;
                case 3:
                    business.updateProductById(scanner);
                    break;
                case 4:
                    business.deleteProductById(scanner);
                    break;
                case 5:
                    business.searchByName(scanner);
                    break;
                case 6:
                    business.sortByPriceAsc();
                    break;
                case 7:
                    business.sortByQuantityDesc();
                    break;
                case 8:
                    System.out.println("Thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le.");
                    break;
            }
        }

        scanner.close();
    }
}