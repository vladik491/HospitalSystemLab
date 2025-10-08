public class Patient {
    private String name;
    private String diagnosis;

    public Patient(String name, String diagnosis) {
        this.name = name;
        this.diagnosis = diagnosis;
    }

    public String getName() {
        return name;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    @Override
    public String toString() {
        return "Patient [Name='" + name + "', Diagnosis='" + diagnosis + "']";
    }
}