import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Hospital {
    private List<Appointment> appointments = new ArrayList<>();
    private List<Patient> patients = new ArrayList<>();

    public void addPatient(Patient patient) { patients.add(patient); }
    public void addAppointment(Appointment appointment) { appointments.add(appointment); }

    public List<Appointment> searchByDoctor(String doctorName) {
        return appointments.stream()
            .filter(app -> app.getDoctor().getName().equalsIgnoreCase(doctorName))
            .collect(Collectors.toList());
    }

    public List<Patient> filterByDiagnosis(String diagnosis) {
        return patients.stream()
            .filter(p -> p.getDiagnosis().equalsIgnoreCase(diagnosis))
            .collect(Collectors.toList());
    }
}