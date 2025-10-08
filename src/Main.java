import java.util.Date;
import java.util.Scanner;
import java.util.List;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
        // Инициализация больницы
        Hospital hospital = new Hospital();

        // Тестовые данные
        Doctor doc1 = new Doctor("Doctor Ivanov MD");
        Doctor doc2 = new Doctor("Doctor Smirnova");
        Patient pat1 = new Patient("Patient Petrov", "Flu");
        Patient pat2 = new Patient("Patient Sidorov", "Flu");
        Patient pat3 = new Patient("Patient Ivanova", "Cold");

        hospital.addPatient(pat1);
        hospital.addPatient(pat2);
        hospital.addPatient(pat3);
        hospital.addAppointment(new Appointment(new Date(), pat1, doc1));
        hospital.addAppointment(new Appointment(new Date(), pat2, doc1));
        hospital.addAppointment(new Appointment(new Date(), pat3, doc2));

        // Консольный UI с UTF-8
        Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);

        // Поиск записей по врачу
        System.out.println("\nВведите имя врача для поиска:");
        String docName = sc.nextLine();
        System.out.println("Raw input for doctor: '" + docName + "'");
        List<Appointment> doctorAppointments = hospital.searchByDoctor(docName);
        System.out.println("Найдено записей: " + doctorAppointments.size());
        doctorAppointments.forEach(System.out::println);

        // Фильтрация пациентов по диагнозу
        System.out.println("\nВведите диагноз для фильтра:");
        String diag = sc.nextLine();
        System.out.println("Raw input for diagnosis: '" + diag + "'");
        List<Patient> filteredPatients = hospital.filterByDiagnosis(diag);
        System.out.println("Найдено пациентов: " + filteredPatients.size());
        filteredPatients.forEach(System.out::println);

        sc.close();
    }
}
