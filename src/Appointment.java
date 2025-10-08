import java.util.Date;

public class Appointment {
    private Date date;
    private Patient patient;
    private Doctor doctor;

    public Appointment(Date date, Patient patient, Doctor doctor) {
        this.date = date;
        this.patient = patient;
        this.doctor = doctor;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public Date getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Appointment [Patient=" + patient.getName() + ", Doctor=" + doctor.getName() + ", Date=" + date + "]";
    }
}