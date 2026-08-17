package HospitalManagementsystem;

import java.util.Scanner;

public class main {

    static Scanner scanner = new Scanner(System.in);
    static HospitalManager hospital = new HospitalManager();

    public static void main(String[] args) {

        boolean running = true;

        System.out.println("========================================");
        System.out.println(" MEDICARE HOSPITAL SYSTEM");
        System.out.println("========================================");

        while (running) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Patient Management");
            System.out.println("2. Bed Management");
            System.out.println("3. Reports");
            System.out.println("4. Exit");
            System.out.println("===============================");

            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    patientManagementMenu();
                    break;

                case 2:
                    bedManagementMenu();
                    break;

                case 3:
                    hospital.displayReports();
                    break;

                case 4:
                    running = false;
                    System.out.println("\nThank you for using MediCare Hospital System.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }


    // ============================================================
    // PATIENT MANAGEMENT MENU
    // ============================================================

    public static void patientManagementMenu() {

        boolean back = false;

        while (!back) {

            System.out.println("\n========== PATIENT MANAGEMENT ==========");
            System.out.println("1. Register Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Display All Patients");
            System.out.println("6. Sort by Surname");
            System.out.println("7. Sort by Patient ID");
            System.out.println("8. Back to Main Menu");
            System.out.println("========================================");

            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    registerPatient();
                    break;

                case 2:
                    searchPatient();
                    break;

                case 3:
                    updatePatient();
                    break;

                case 4:
                    deletePatient();
                    break;

                case 5:
                    hospital.displayAllPatients();
                    break;

                case 6:
                    hospital.sortBySurname();
                    System.out.println("Patients sorted by surname.");
                    break;

                case 7:
                    hospital.sortByPatientId();
                    System.out.println("Patients sorted by patient ID.");
                    break;

                case 8:
                    back = true;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }


    // ============================================================
    // REGISTER PATIENT
    // ============================================================

    public static void registerPatient() {

        System.out.println("\n========== REGISTER PATIENT ==========");

        System.out.print("Enter Patient ID: ");
        String patientId = scanner.nextLine();

        // Check whether ID already exists
        if (hospital.searchPatient(patientId) != null) {
            System.out.println("A patient with this ID already exists.");
            return;
        }

        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Gender: ");
        String gender = scanner.nextLine();

        System.out.print("Enter Medical Condition: ");
        String medicalCondition = scanner.nextLine();

        System.out.println("\nSelect Patient Category:");
        System.out.println("1. Inpatient");
        System.out.println("2. Outpatient");
        System.out.println("3. Emergency");

        System.out.print("Enter choice: ");
        int categoryChoice = scanner.nextInt();
        scanner.nextLine();

        Patient patient;

        switch (categoryChoice) {

            case 1:

                patient = new Inpatient(
                        patientId,
                        firstName,
                        lastName,
                        age,
                        gender,
                        medicalCondition,
                        "",
                        ""
                );

                break;

            case 2:

                patient = new Patient(
                        patientId,
                        firstName,
                        lastName,
                        age,
                        gender,
                        medicalCondition,
                        PatientCategory.OUTPATIENT
                );

                break;

            case 3:

                patient = new Patient(
                        patientId,
                        firstName,
                        lastName,
                        age,
                        gender,
                        medicalCondition,
                        PatientCategory.EMERGENCY
                );

                break;

            default:

                System.out.println("Invalid patient category.");
                return;
        }

        if (hospital.registerPatient(patient)) {

            System.out.println("\nPatient registered successfully!");

        } else {

            System.out.println("\nPatient registration failed.");
        }
    }


    // ============================================================
    // SEARCH PATIENT
    // ============================================================

    public static void searchPatient() {

        System.out.println("\n========== SEARCH PATIENT ==========");

        System.out.print("Enter Patient ID: ");
        String patientId = scanner.nextLine();

        Patient patient = hospital.searchPatient(patientId);

        if (patient != null) {

            System.out.println("\nPatient found:");
            patient.displayDetails();

        } else {

            System.out.println("Patient not found.");
        }
    }


    // ============================================================
    // UPDATE PATIENT
    // ============================================================

    public static void updatePatient() {

        System.out.println("\n========== UPDATE PATIENT ==========");

        System.out.print("Enter Patient ID: ");
        String patientId = scanner.nextLine();

        Patient patient = hospital.searchPatient(patientId);

        if (patient == null) {

            System.out.println("Patient not found.");
            return;
        }

        System.out.println("\nEnter the new patient information.");

        System.out.print("First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Gender: ");
        String gender = scanner.nextLine();

        System.out.print("Medical Condition: ");
        String medicalCondition = scanner.nextLine();

        if (hospital.updatePatient(
                patientId,
                firstName,
                lastName,
                age,
                gender,
                medicalCondition)) {

            System.out.println("\nPatient updated successfully!");

        } else {

            System.out.println("\nPatient update failed.");
        }
    }


    // ============================================================
    // DELETE PATIENT
    // ============================================================

    public static void deletePatient() {

        System.out.println("\n========== DELETE PATIENT ==========");

        System.out.print("Enter Patient ID: ");
        String patientId = scanner.nextLine();

        Patient patient = hospital.searchPatient(patientId);

        if (patient == null) {

            System.out.println("Patient not found.");
            return;
        }

        System.out.println("\nPatient found:");
        patient.displayDetails();

        System.out.print("Are you sure you want to delete this patient? (Y/N): ");
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("Y")) {

            if (hospital.deletePatient(patientId)) {

                System.out.println("Patient deleted successfully!");

            } else {

                System.out.println("Unable to delete patient.");
            }

        } else {

            System.out.println("Delete cancelled.");
        }
    }


    // ============================================================
    // BED MANAGEMENT MENU
    // ============================================================

    public static void bedManagementMenu() {

        boolean back = false;

        while (!back) {

            System.out.println("\n========== BED MANAGEMENT ==========");
            System.out.println("1. Allocate Bed");
            System.out.println("2. Release Bed");
            System.out.println("3. Display Ward Layout");
            System.out.println("4. Display Available Beds");
            System.out.println("5. Display Occupied Beds");
            System.out.println("6. Back to Main Menu");
            System.out.println("====================================");

            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    allocateBed();
                    break;

                case 2:
                    releaseBed();
                    break;

                case 3:
                    hospital.displayWardLayout();
                    break;

                case 4:
                    hospital.displayAvailableBeds();
                    break;

                case 5:
                    hospital.displayOccupiedBeds();
                    break;

                case 6:
                    back = true;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }


    // ============================================================
    // ALLOCATE BED
    // ============================================================

    public static void allocateBed() {

        System.out.println("\n========== ALLOCATE BED ==========");

        System.out.print("Enter Patient ID: ");
        String patientId = scanner.nextLine();

        Patient patient = hospital.searchPatient(patientId);

        if (patient == null) {

            System.out.println("Patient not found.");
            return;
        }

        if (!(patient instanceof Inpatient)) {

            System.out.println("Only inpatient patients can be allocated a bed.");
            return;
        }

        System.out.print("Enter Bed Number (e.g. B01): ");
        String bedNumber = scanner.nextLine();

        if (hospital.allocateBed(patientId, bedNumber)) {

            System.out.println("Bed allocated successfully!");

        } else {

            System.out.println("Unable to allocate bed.");
            System.out.println("Please check that the bed exists and is available.");
        }
    }


    // ============================================================
    // RELEASE BED
    // ============================================================

    public static void releaseBed() {

        System.out.println("\n========== RELEASE BED ==========");

        System.out.print("Enter Bed Number (e.g. B01): ");
        String bedNumber = scanner.nextLine();

        if (hospital.releaseBed(bedNumber)) {

            System.out.println("Bed released successfully!");

        } else {

            System.out.println("Unable to release bed.");
            System.out.println("The bed may not exist or may already be empty.");
        }
    }
}