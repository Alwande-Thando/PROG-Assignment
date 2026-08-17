package HospitalManagementsystem;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HospitalManager {private List<Patient> patients;
    private Bed[][] beds;

    public HospitalManager() {

        patients = new ArrayList<>();

        // 4 x 5 bed layout
        beds = new Bed[4][5];

        int bedNumber = 1;

        for (int row = 0; row < 4; row++) {

            for (int column = 0; column < 5; column++) {

                String number = String.format("B%02d", bedNumber);

                beds[row][column] = new Bed(number);

                bedNumber++;
            }
        }
    }

    // ============================================================
    // PATIENT MANAGEMENT
    // ============================================================

    public boolean registerPatient(Patient patient) {

        if (patient == null) {
            return false;
        }

        if (searchPatient(patient.getPatientId()) != null) {
            return false;
        }

        patients.add(patient);

        return true;
    }

    public Patient searchPatient(String patientId) {

        for (Patient patient : patients) {

            if (patient.getPatientId().equalsIgnoreCase(patientId)) {
                return patient;
            }
        }

        return null;
    }

    public boolean deletePatient(String patientId) {

        Patient patient = searchPatient(patientId);

        if (patient == null) {
            return false;
        }

        // If inpatient, release their bed first
        if (patient instanceof Inpatient) {

            Inpatient inpatient = (Inpatient) patient;

            releaseBed(inpatient.getBedNumber());
        }

        patients.remove(patient);

        return true;
    }

    public boolean updatePatient(String patientId,
                                 String firstName,
                                 String lastName,
                                 int age,
                                 String gender,
                                 String medicalCondition) {

        Patient patient = searchPatient(patientId);

        if (patient == null) {
            return false;
        }

        patient.setFirstName(firstName);
        patient.setLastName(lastName);
        patient.setAge(age);
        patient.setGender(gender);
        patient.setMedicalCondition(medicalCondition);

        return true;
    }

    public List<Patient> getPatients() {
        return patients;
    }

    public void displayAllPatients() {

        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }

        System.out.println("\n========== ALL PATIENTS ==========");

        for (Patient patient : patients) {
            patient.displayDetails();
        }
    }

    // ============================================================
    // SORTING
    // ============================================================

    public void sortBySurname() {

        patients.sort(
                Comparator.comparing(Patient::getLastName,
                        String.CASE_INSENSITIVE_ORDER)
        );
    }

    public void sortByPatientId() {

        patients.sort(
                Comparator.comparing(Patient::getPatientId,
                        String.CASE_INSENSITIVE_ORDER)
        );
    }

    // ============================================================
    // BED MANAGEMENT
    // ============================================================

    public Bed findBed(String bedNumber) {

        for (int row = 0; row < 4; row++) {

            for (int column = 0; column < 5; column++) {

                if (beds[row][column].getBedNumber()
                        .equalsIgnoreCase(bedNumber)) {

                    return beds[row][column];
                }
            }
        }

        return null;
    }

    public boolean allocateBed(String patientId, String bedNumber) {

        Patient patient = searchPatient(patientId);

        // HospitalManagementsystem.Patient must exist
        if (patient == null) {
            return false;
        }

        // Only Inpatients can receive beds
        if (!(patient instanceof Inpatient)) {
            return false;
        }

        Inpatient inpatient = (Inpatient) patient;

        // Check if patient already has a bed
        if (inpatient.getBedNumber() != null
                && !inpatient.getBedNumber().isEmpty()) {

            return false;
        }

        Bed bed = findBed(bedNumber);

        // HospitalManagementsystem.Bed doesn't exist
        if (bed == null) {
            return false;
        }

        // HospitalManagementsystem.Bed already occupied
        if (bed.isOccupied()) {
            return false;
        }

        // Allocate
        if (bed.allocate(inpatient)) {

            inpatient.setWardNumber("Ward 1");
            inpatient.setBedNumber(bedNumber);

            return true;
        }

        return false;
    }

    public boolean releaseBed(String bedNumber) {

        Bed bed = findBed(bedNumber);

        if (bed == null || !bed.isOccupied()) {
            return false;
        }

        Inpatient inpatient = bed.getPatient();

        if (inpatient != null) {
            inpatient.setBedNumber("");
            inpatient.setWardNumber("");
        }

        bed.release();

        return true;
    }

    public void displayWardLayout() {

        System.out.println("\n========== WARD LAYOUT ==========");

        for (int row = 0; row < 4; row++) {

            for (int column = 0; column < 5; column++) {

                Bed bed = beds[row][column];

                if (bed.isOccupied()) {
                    System.out.print(
                            "[" + bed.getBedNumber() + " X] "
                    );
                } else {
                    System.out.print(
                            "[" + bed.getBedNumber() + " ] "
                    );
                }
            }

            System.out.println();
        }
    }

    public void displayAvailableBeds() {

        System.out.println("\n========== AVAILABLE BEDS ==========");

        boolean found = false;

        for (int row = 0; row < 4; row++) {

            for (int column = 0; column < 5; column++) {

                Bed bed = beds[row][column];

                if (!bed.isOccupied()) {

                    System.out.println(bed.getBedNumber());

                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No available beds.");
        }
    }

    public void displayOccupiedBeds() {

        System.out.println("\n========== OCCUPIED BEDS ==========");

        boolean found = false;

        for (int row = 0; row < 4; row++) {

            for (int column = 0; column < 5; column++) {

                Bed bed = beds[row][column];

                if (bed.isOccupied()) {

                    System.out.println(
                            bed.getBedNumber()
                                    + " - HospitalManagementsystem.Patient: "
                                    + bed.getPatient().getPatientId()
                    );

                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No occupied beds.");
        }
    }

    public int getAvailableBedCount() {

        int count = 0;

        for (int row = 0; row < 4; row++) {

            for (int column = 0; column < 5; column++) {

                if (!beds[row][column].isOccupied()) {
                    count++;
                }
            }
        }

        return count;
    }

    public int getOccupiedBedCount() {

        return 20 - getAvailableBedCount();
    }

    // ============================================================
    // REPORTS
    // ============================================================

    public int getTotalPatients() {
        return patients.size();
    }

    public double getOccupancyPercentage() {

        return (getOccupiedBedCount() / 20.0) * 100;
    }

    public void displayReports() {

        System.out.println("\n========================================");
        System.out.println(" REPORTS");
        System.out.println("========================================");

        System.out.println(
                "Total registered patients: "
                        + getTotalPatients()
        );

        System.out.println(
                "Total available beds: "
                        + getAvailableBedCount()
        );

        System.out.println(
                "Total occupied beds: "
                        + getOccupiedBedCount()
        );

        System.out.printf(
                "Ward occupancy: %.2f%%%n",
                getOccupancyPercentage()
        );

        System.out.println("========================================");
    }

}
