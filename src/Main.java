import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Hospital hospital = new Hospital();
        Doctor doc = new Doctor("Доктор Иванов");
        Patient pat = new Patient("Пациент Петров", "Грипп");
        hospital.addPatient(pat);
        hospital.addAppointment(new Appointment(new Date(), pat, doc));

        Scanner sc = new Scanner(System.in);
        System.out.println("Введите имя врача для поиска:");
        String docName = sc.nextLine();
        hospital.searchByDoctor(docName).forEach(a -> System.out.println(a.getDate() + " - " + a.getPatient().getName()));

        System.out.println("Введите диагноз для фильтра:");
        String diag = sc.nextLine();
        hospital.filterByDiagnosis(diag).forEach(p -> System.out.println(p.getName()));
    }
}