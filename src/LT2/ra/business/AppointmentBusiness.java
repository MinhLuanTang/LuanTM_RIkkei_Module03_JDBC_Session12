package LT2.ra.business;

import LT2.ra.entity.Appointment;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class AppointmentBusiness {
    private final List<Appointment> appointments = new ArrayList<>();

    public void addAppointment(Scanner scanner) {
        Appointment appointment = new Appointment();
        appointment.inputData(scanner);

        while (isDuplicateId(appointment.getAppointmentId())) {
            System.out.println("Loi: Ma lich hen da ton tai! Nhap ma khac.");
            System.out.print("Nhap ma lich hen (6 ky tu): ");
            String newId = scanner.nextLine().trim().toUpperCase();
            if (newId.matches("^[A-Z0-9]{6}$")) {
                appointment.setAppointmentId(newId);
            } else {
                System.out.println("Loi: Ma lich hen phai gom dung 6 ky tu chu/so.");
            }
        }

        appointments.add(appointment);
        System.out.println("Da them lich hen thanh cong.");
    }

    public void displaySortedAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("Danh sach lich hen dang rong.");
            return;
        }
        System.out.println("--- Danh sach lich hen (tang dan theo ngay) ---");
        appointments.stream()
                .sorted(Comparator.comparing(Appointment::getAppointmentDate))
                .forEach(System.out::println);
    }

    public List<Appointment> searchByPatientName(Scanner scanner) {
        System.out.print("Nhap ten benh nhan can tim: ");
        String keyword = scanner.nextLine().trim().toLowerCase();

        List<Appointment> results = appointments.stream()
                .filter(a -> a.getPatientName() != null
                        && a.getPatientName().toLowerCase().contains(keyword))
                .collect(Collectors.toList());

        if (results.isEmpty()) {
            System.out.println("Khong tim thay lich hen nao cho benh nhan: " + keyword);
        } else {
            System.out.println("--- Ket qua tim kiem (" + results.size() + ") ---");
            results.forEach(System.out::println);
        }
        return results;
    }

    public void updateAppointmentById(Scanner scanner) {
        System.out.print("Nhap ma lich hen can cap nhat: ");
        String targetId = scanner.nextLine().trim().toUpperCase();

        Optional<Appointment> found = appointments.stream()
                .filter(a -> targetId.equalsIgnoreCase(a.getAppointmentId()))
                .findFirst();

        found.ifPresentOrElse(
                appointment -> {
                    System.out.println("Dang cap nhat lich hen " + appointment.getAppointmentId() + ":");
                    appointment.inputPatientName(scanner);
                    appointment.inputPhoneNumber(scanner);
                    appointment.inputAppointmentDate(scanner);
                    appointment.inputDoctor(scanner);
                    System.out.println("Cap nhat lich hen thanh cong.");
                },
                () -> System.out.println("Khong tim thay lich hen co ma: " + targetId)
        );
    }

    public void deleteAppointmentById(Scanner scanner) {
        System.out.print("Nhap ma lich hen can xoa: ");
        String targetId = scanner.nextLine().trim().toUpperCase();

        Optional<Appointment> found = appointments.stream()
                .filter(a -> targetId.equalsIgnoreCase(a.getAppointmentId()))
                .findFirst();

        if (found.isEmpty()) {
            System.out.println("Khong tim thay lich hen co ma: " + targetId);
            return;
        }

        while (true) {
            System.out.print("Xac nhan xoa lich hen " + targetId + "? (Y/N): ");
            String confirm = scanner.nextLine().trim().toUpperCase();
            if ("Y".equals(confirm)) {
                appointments.remove(found.get());
                System.out.println("Da xoa lich hen " + targetId + ".");
                return;
            }
            if ("N".equals(confirm)) {
                System.out.println("Da huy thao tac xoa.");
                return;
            }
            System.out.println("Chi nhap Y hoac N.");
        }
    }

    public void showStatistics() {
        System.out.println("=== THONG KE LICH HEN ===");
        System.out.println("Tong so lich hen: " + appointments.size());

        if (appointments.isEmpty()) {
            return;
        }

        Map<String, Long> countByDoctor = appointments.stream()
                .collect(Collectors.groupingBy(Appointment::getDoctor, Collectors.counting()));

        System.out.println("So lich hen theo tung bac si:");
        countByDoctor.forEach((doc, count) -> System.out.println("- " + doc + ": " + count));
    }

    private boolean isDuplicateId(String id) {
        return appointments.stream()
                .anyMatch(a -> id.equalsIgnoreCase(a.getAppointmentId()));
    }
}