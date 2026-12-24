package LT2.ra.entity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Appointment {
    public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private String appointmentId;
    private String patientName;
    private String phoneNumber;
    private LocalDate appointmentDate;
    private String doctor;

    public Appointment() {
    }

    public Appointment(String appointmentId, String patientName, String phoneNumber,
                       LocalDate appointmentDate, String doctor) {
        this.appointmentId = appointmentId;
        this.patientName = patientName;
        this.phoneNumber = phoneNumber;
        this.appointmentDate = appointmentDate;
        this.doctor = doctor;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getDoctor() {
        return doctor;
    }

    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }

    public void inputData(Scanner scanner) {
        while (true) {
            System.out.print("Nhap ma lich hen (6 ky tu, VD: APT001): ");
            String id = scanner.nextLine().trim().toUpperCase();
            if (id.matches("^[A-Z0-9]{6}$")) {
                this.appointmentId = id;
                break;
            }
            System.out.println("Loi: Ma lich hen phai gom dung 6 ky tu chu/so.");
        }

        inputPatientName(scanner);
        inputPhoneNumber(scanner);
        inputAppointmentDate(scanner);
        inputDoctor(scanner);
    }

    public void inputPatientName(Scanner scanner) {
        while (true) {
            System.out.print("Nhap ten benh nhan (10-50 ky tu): ");
            String name = scanner.nextLine().trim();
            if (name.length() >= 10 && name.length() <= 50) {
                this.patientName = name;
                break;
            }
            System.out.println("Loi: Ten benh nhan phai tu 10 den 50 ky tu.");
        }
    }

    public void inputPhoneNumber(Scanner scanner) {
        while (true) {
            System.out.print("Nhap SDT di dong VN (VD: 0912345678): ");
            String phone = scanner.nextLine().trim();
            if (phone.matches("^(03|05|07|08|09)\\d{8}$")) {
                this.phoneNumber = phone;
                break;
            }
            System.out.println("Loi: SDT khong dung dinh dang di dong Viet Nam.");
        }
    }

    public void inputAppointmentDate(Scanner scanner) {
        while (true) {
            System.out.print("Nhap ngay hen kham (dd/MM/yyyy): ");
            String dateStr = scanner.nextLine().trim();
            try {
                this.appointmentDate = LocalDate.parse(dateStr, DATE_FORMATTER);
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Loi: Dinh dang ngay khong hop le! Nhap theo dd/MM/yyyy.");
            }
        }
    }

    public void inputDoctor(Scanner scanner) {
        while (true) {
            System.out.print("Nhap bac si phu trach (toi da 200 ky tu): ");
            String doc = scanner.nextLine().trim();
            if (!doc.isEmpty() && doc.length() <= 200) {
                this.doctor = doc;
                break;
            }
            System.out.println("Loi: Ten bac si khong duoc rong va toi da 200 ky tu.");
        }
    }

    @Override
    public String toString() {
        String dateText = (appointmentDate != null) ? appointmentDate.format(DATE_FORMATTER) : "N/A";
        return "Ma: " + appointmentId
                + " | Benh nhan: " + patientName
                + " | SDT: " + phoneNumber
                + " | Ngay hen: " + dateText
                + " | Bac si: " + doctor;
    }
}