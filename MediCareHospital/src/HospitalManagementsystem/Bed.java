package HospitalManagementsystem;

public class Bed {  private String bedNumber;
    private boolean occupied;
    private Inpatient patient;

    public Bed(String bedNumber) {
        this.bedNumber = bedNumber;
        this.occupied = false;
        this.patient = null;
    }

    public String getBedNumber() {
        return bedNumber;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public Inpatient getPatient() {
        return patient;
    }

    public boolean allocate(Inpatient patient) {

        if (occupied) {
            return false;
        }

        this.patient = patient;
        this.occupied = true;

        return true;
    }

    public boolean release() {

        if (!occupied) {
            return false;
        }

        this.patient = null;
        this.occupied = false;

        return true;
    }

    @Override
    public String toString() {

        if (occupied) {
            return bedNumber + " - OCCUPIED (" +
                    patient.getPatientId() + ")";
        }

        return bedNumber + " - AVAILABLE";
    }
}