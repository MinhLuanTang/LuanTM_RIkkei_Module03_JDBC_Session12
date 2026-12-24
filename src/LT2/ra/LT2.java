package LT2.ra;

import LT2.ra.business.AppointmentBusiness;

import java.util.Scanner;

public class LT2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AppointmentBusiness business = new AppointmentBusiness();
        int choice = 0;

        while (choice != 7) {
            System.out.println("*********************QUẢN LÝ LỊCH HẸN********************");
            System.out.println("1. Thêm lịch hẹn");
            System.out.println("2. Hiển thị danh sách lịch hẹn");
            System.out.println("3. Tìm kiếm lịch hẹn theo tên bệnh nhân");
            System.out.println("4. Cập nhật lịch hẹn theo mã lịch hẹn");
            System.out.println("5. Xóa lịch hẹn theo mã lịch hẹn");
            System.out.println("6. Thống kê");
            System.out.println("7. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so nguyen tu 1 den 7.");
                continue;
            }

            switch (choice) {
                case 1:
                    business.addAppointment(scanner);
                    break;
                case 2:
                    business.displaySortedAppointments();
                    break;
                case 3:
                    business.searchByPatientName(scanner);
                    break;
                case 4:
                    business.updateAppointmentById(scanner);
                    break;
                case 5:
                    business.deleteAppointmentById(scanner);
                    break;
                case 6:
                    business.showStatistics();
                    break;
                case 7:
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