import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Hospital {
    private List<Appointment> appointments = new ArrayList<>();
    private List<Patient> patients = new ArrayList<>();

    public void addPatient(Patient patient) {
        patients.add(patient);
        System.out.println("Added patient: " + patient);
    }

    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);
        System.out.println("Added appointment: " + appointment);
    }

    public List<Appointment> searchByDoctor(String doctorName) {
        String normalizedInput = doctorName.trim().toLowerCase();
        System.out.println("Search for doctor: '" + normalizedInput + "'");
        List<Appointment> result = appointments.stream()
            .filter(app -> {
                String doctorNameStored = app.getDoctor().getName().trim().toLowerCase();
                System.out.println("Comparing with: '" + doctorNameStored + "'");
                return doctorNameStored.equals(normalizedInput);
            })
            .collect(Collectors.toList());
        return result;
    }

    public List<Patient> filterByDiagnosis(String diagnosis) {
        String normalizedInput = diagnosis.trim().toLowerCase();
        System.out.println("Search for diagnosis: '" + normalizedInput + "'");
        List<Patient> result = patients.stream()
            .filter(p -> {
                String diagnosisStored = p.getDiagnosis().trim().toLowerCase();
                System.out.println("Comparing with: '" + diagnosisStored + "'");
                return diagnosisStored.equals(normalizedInput);
            })
            .collect(Collectors.toList());
        return result;
    }
}