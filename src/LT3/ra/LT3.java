package LT3.ra;

import LT3.ra.business.OrderBusiness;

import java.util.Scanner;

public class LT3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OrderBusiness business = new OrderBusiness();
        int choice = 0;

        while (choice != 10) {
            System.out.println("*********************QUẢN LÝ ĐƠN HÀNG********************");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Hiển thị danh sách đơn hàng");
            System.out.println("3. Cập nhật trạng thái đơn hàng theo mã đơn hàng");
            System.out.println("4. Xóa đơn hàng theo mã đơn hàng");
            System.out.println("5. Tìm kiếm đơn hàng theo tên khách hàng");
            System.out.println("6. Thống kê tổng số đơn hàng");
            System.out.println("7. Thống kê tổng doanh thu các đơn hàng có trạng thái Delivered");
            System.out.println("8. Thống kê số lượng đơn hàng theo từng trạng thái");
            System.out.println("9. Tìm kiếm đơn hàng có giá trị lớn nhất");
            System.out.println("10. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so nguyen tu 1 den 10.");
                continue;
            }

            switch (choice) {
                case 1:
                    business.addOrder(scanner);
                    break;
                case 2:
                    business.displaySortedByAmountDesc();
                    break;
                case 3:
                    business.updateOrderStatus(scanner);
                    break;
                case 4:
                    business.deleteOrderById(scanner);
                    break;
                case 5:
                    business.searchByCustomerName(scanner);
                    break;
                case 6:
                    business.showTotalOrders();
                    break;
                case 7:
                    business.showDeliveredRevenue();
                    break;
                case 8:
                    business.showCountByStatus();
                    break;
                case 9:
                    business.showMaxOrder();
                    break;
                case 10:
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