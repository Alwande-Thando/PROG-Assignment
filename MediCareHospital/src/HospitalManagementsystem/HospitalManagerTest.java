package HospitalManagementsystem;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HospitalManagerTest {

    private HospitalManager hospital;

    @BeforeEach
    public void setUp() {
        hospital = new HospitalManager();
    }

    // ============================================================
    // TEST 1: REGISTER PATIENT
    // ============================================================

    @Test
    public void testRegisterPatient() {

        Patient patient = new Patient(
                "P001",
                "John",
                "Smith",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        boolean result = hospital.registerPatient(patient);

        assertTrue(result);
        assertNotNull(hospital.searchPatient("P001"));
    }


    // ============================================================
    // TEST 2: SEARCH PATIENT
    // ============================================================

    @Test
    public void testSearchPatient() {

        Patient patient = new Patient(
                "P002",
                "Sarah",
                "Brown",
                25,
                "Female",
                "Asthma",
                PatientCategory.OUTPATIENT
        );

        hospital.registerPatient(patient);

        Patient found = hospital.searchPatient("P002");

        assertNotNull(found);
        Assertions.assertEquals("P002", found.getPatientId());
        Assertions.assertEquals("Sarah", found.getFirstName());
        Assertions.assertEquals("Brown", found.getLastName());
    }


    // ============================================================
    // TEST 3: UPDATE PATIENT
    // ============================================================

    @Test
    public void testUpdatePatient() {

        Patient patient = new Patient(
                "P003",
                "John",
                "Doe",
                20,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        hospital.registerPatient(patient);

        boolean result = hospital.updatePatient(
                "P003",
                "James",
                "Doe",
                21,
                "Male",
                "Pneumonia"
        );

        assertTrue(result);

        Patient updated = hospital.searchPatient("P003");

        Assertions.assertEquals("James", updated.getFirstName());
        Assertions.assertEquals("Doe", updated.getLastName());
        Assertions.assertEquals(21, updated.getAge());
        Assertions.assertEquals("Pneumonia",
                updated.getMedicalCondition());
    }


    // ============================================================
    // TEST 4: DELETE PATIENT
    // ============================================================

    @Test
    public void testDeletePatient() {

        Patient patient = new Patient(
                "P004",
                "Alice",
                "Jones",
                35,
                "Female",
                "Fever",
                PatientCategory.OUTPATIENT
        );

        hospital.registerPatient(patient);

        boolean result = hospital.deletePatient("P004");

        assertTrue(result);
        assertNull(hospital.searchPatient("P004"));
    }


    // ============================================================
    // TEST 5: ALLOCATE BED
    // ============================================================

    @Test
    public void testAllocateBed() {

        Inpatient patient = new Inpatient(
                "P005",
                "Peter",
                "Williams",
                40,
                "Male",
                "Infection",
                "",
                ""
        );

        hospital.registerPatient(patient);

        boolean result =
                hospital.allocateBed("P005", "B01");

        assertTrue(result);

        Assertions.assertEquals(
                "B01",
                patient.getBedNumber()
        );

        Assertions.assertEquals(
                "Ward 1",
                patient.getWardNumber()
        );
    }


    // ============================================================
    // TEST 6: RELEASE BED
    // ============================================================

    @Test
    public void testReleaseBed() {

        Inpatient patient = new Inpatient(
                "P006",
                "Mary",
                "Miller",
                45,
                "Female",
                "Broken arm",
                "",
                ""
        );

        hospital.registerPatient(patient);

        hospital.allocateBed("P006", "B02");

        boolean result =
                hospital.releaseBed("B02");

        assertTrue(result);

        Assertions.assertEquals(
                "",
                patient.getBedNumber()
        );

        Assertions.assertEquals(
                "",
                patient.getWardNumber()
        );

        assertEquals(
                20,
                hospital.getAvailableBedCount()
        );
    }


    // ============================================================
    // TEST 7: PREVENT DUPLICATE PATIENT IDs
    // ============================================================

    @Test
    public void testPreventDuplicatePatientIds() {

        Patient patient1 = new Patient(
                "P007",
                "John",
                "Smith",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        Patient patient2 = new Patient(
                "P007",
                "Michael",
                "Brown",
                35,
                "Male",
                "Cold",
                PatientCategory.OUTPATIENT
        );

        assertTrue(
                hospital.registerPatient(patient1)
        );

        assertFalse(
                hospital.registerPatient(patient2)
        );

        assertEquals(
                1,
                hospital.getTotalPatients()
        );
    }


    // ============================================================
    // TEST 8: PREVENT OCCUPIED BED ALLOCATION
    // ============================================================

    @Test
    public void testPreventOccupiedBed() {

        Inpatient patient1 = new Inpatient(
                "P008",
                "Tom",
                "Green",
                30,
                "Male",
                "Flu",
                "",
                ""
        );

        Inpatient patient2 = new Inpatient(
                "P009",
                "Sam",
                "Black",
                40,
                "Male",
                "Fever",
                "",
                ""
        );

        hospital.registerPatient(patient1);
        hospital.registerPatient(patient2);

        assertTrue(
                hospital.allocateBed("P008", "B03")
        );

        assertFalse(
                hospital.allocateBed("P009", "B03")
        );

        Assertions.assertEquals(
                "B03",
                patient1.getBedNumber()
        );

        Assertions.assertEquals(
                "",
                patient2.getBedNumber()
        );
    }


    // ============================================================
    // TEST 9: PREVENT ALLOCATION WHEN ALL 20 BEDS ARE OCCUPIED
    // ============================================================

    @Test
    public void testPreventAllocationWhenAllBedsOccupied() {

        // Fill all 20 beds
        for (int i = 1; i <= 20; i++) {

            String patientId =
                    String.format("P%03d", i);

            String bedNumber =
                    String.format("B%02d", i);

            Inpatient patient = new Inpatient(
                    patientId,
                    "HospitalManagementsystem.Patient",
                    "Test" + i,
                    20,
                    "Male",
                    "Condition",
                    "",
                    ""
            );

            hospital.registerPatient(patient);

            assertTrue(
                    hospital.allocateBed(
                            patientId,
                            bedNumber
                    )
            );
        }

        // Confirm that all 20 beds are occupied
        assertEquals(
                0,
                hospital.getAvailableBedCount()
        );

        assertEquals(
                20,
                hospital.getOccupiedBedCount()
        );

        // Create a 21st inpatient
        Inpatient extraPatient = new Inpatient(
                "P021",
                "Extra",
                "HospitalManagementsystem.Patient",
                25,
                "Male",
                "Condition",
                "",
                ""
        );

        hospital.registerPatient(extraPatient);

        // There should be no available bed
        assertFalse(
                hospital.allocateBed(
                        "P021",
                        "B01"
                )
        );

        Assertions.assertEquals(
                "",
                extraPatient.getBedNumber()
        );
    }


    // ============================================================
    // TEST 10: SORT PATIENTS BY SURNAME
    // ============================================================

    @Test
    public void testSortBySurname() {

        Patient patient1 = new Patient(
                "P011",
                "John",
                "Zulu",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        Patient patient2 = new Patient(
                "P010",
                "Jane",
                "Adams",
                25,
                "Female",
                "Cold",
                PatientCategory.OUTPATIENT
        );

        hospital.registerPatient(patient1);
        hospital.registerPatient(patient2);

        hospital.sortBySurname();

        assertEquals(
                "Adams",
                hospital.getPatients()
                        .get(0)
                        .getLastName()
        );

        assertEquals(
                "Zulu",
                hospital.getPatients()
                        .get(1)
                        .getLastName()
        );
    }
}