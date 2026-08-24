package com.mycompany.assignment1prog1b;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class HospitalSystemTest {

    private HospitalSystem hospitalSystem;

    @BeforeEach
    public void setUp() {
        hospitalSystem = new HospitalSystem();
    }

    private Patient registerOutpatient(String id, String first, String last) throws DuplicatePatientIdException {
        Patient patient = new Patient(id, first, last, 30, "Female", "Flu", PatientCategory.OUTPATIENT);
        hospitalSystem.registerPatient(patient);
        return patient;
    }

    private Inpatient registerInpatient(String id, String first, String last) throws DuplicatePatientIdException {
        Inpatient patient = new Inpatient(id, first, last, 45, "Male", "Fracture", 1);
        hospitalSystem.registerPatient(patient);
        return patient;
    }

    @Test
    public void testRegisterPatient() throws Exception {
        registerOutpatient("P001", "John", "Smith");
        assertEquals(1, hospitalSystem.getTotalPatients());
        assertEquals("John", hospitalSystem.findPatientById("P001").getFirstName());
    }

    @Test
    public void testSearchPatient() throws Exception {
        registerOutpatient("P002", "Jane", "Doe");
        Patient found = hospitalSystem.searchPatient("P002");
        assertEquals("Doe", found.getLastName());
    }

    @Test
    public void testSearchPatientNotFoundThrowsException() {
        assertThrows(PatientNotFoundException.class, () -> hospitalSystem.searchPatient("NOPE"));
    }

    @Test
    public void testUpdatePatientDetails() throws Exception {
        registerOutpatient("P003", "Sam", "Green");
        Patient patient = hospitalSystem.searchPatient("P003");
        patient.setMedicalCondition("Recovered");
        patient.setAge(40);

        Patient updated = hospitalSystem.searchPatient("P003");
        assertEquals("Recovered", updated.getMedicalCondition());
        assertEquals(40, updated.getAge());
    }

    @Test
    public void testDeletePatient() throws Exception {
        registerOutpatient("P004", "Alex", "Brown");
        hospitalSystem.deletePatient("P004");
        assertEquals(0, hospitalSystem.getTotalPatients());
        assertThrows(PatientNotFoundException.class, () -> hospitalSystem.searchPatient("P004"));
    }

    @Test
    public void testDeletePatientNotFoundThrowsException() {
        assertThrows(PatientNotFoundException.class, () -> hospitalSystem.deletePatient("MISSING"));
    }

    @Test
    public void testAllocateBed() throws Exception {
        registerInpatient("P005", "Nomvula", "Khumalo");
        hospitalSystem.allocateBed("P005", "B01");

        Inpatient patient = (Inpatient) hospitalSystem.searchPatient("P005");
        assertEquals("B01", patient.getBedNumber());
        assertFalse(hospitalSystem.getWard().isBedAvailable("B01"));
        assertEquals(1, hospitalSystem.getTotalOccupiedBeds());
    }

    @Test
    public void testReleaseBed() throws Exception {
        registerInpatient("P006", "Thabo", "Nkosi");
        hospitalSystem.allocateBed("P006", "B02");
        hospitalSystem.releaseBed("P006");

        Inpatient patient = (Inpatient) hospitalSystem.searchPatient("P006");
        assertNull(patient.getBedNumber());
        assertTrue(hospitalSystem.getWard().isBedAvailable("B02"));
        assertEquals(0, hospitalSystem.getTotalOccupiedBeds());
    }

    @Test
    public void testPreventDuplicatePatientIds() throws Exception {
        registerOutpatient("P007", "Lisa", "Adams");
        assertThrows(DuplicatePatientIdException.class,
                () -> registerOutpatient("P007", "Lisa", "Duplicate"));
    }

    @Test
    public void testPreventAllocatingAnOccupiedBed() throws Exception {
        registerInpatient("P008", "Kabelo", "Molefe");
        registerInpatient("P009", "Zanele", "Dlamini");

        hospitalSystem.allocateBed("P008", "B03");

        assertThrows(BedNotAvailableException.class, () -> hospitalSystem.allocateBed("P009", "B03"));
    }

    @Test
    public void testPreventBedAllocationWhenAllBedsAreOccupied() throws Exception {
        //fill all 20 beds
        for (int i = 1; i <= Ward.TOTAL_BEDS; i++) {
            String id = "P" + String.format("%03d", i);
            registerInpatient(id, "First" + i, "Last" + i);
            hospitalSystem.allocateBed(id, String.format("B%02d", i));
        }
        assertEquals(0, hospitalSystem.getWard().getAvailableBedCount());

        //register one more inpatient and try to allocate a bed - should fail
        registerInpatient("P021", "Extra", "Patient");
        assertThrows(BedNotAvailableException.class, () -> hospitalSystem.allocateBed("P021", "B01"));
    }

    @Test
    public void testSortPatientsBySurname() throws Exception {
        registerOutpatient("P010", "Zoe", "Zulu");
        registerOutpatient("P011", "Amy", "Adams");
        registerOutpatient("P012", "Ben", "Mokoena");

        List<Patient> sorted = hospitalSystem.getPatientsSortedBySurname();
        assertEquals("Adams", sorted.get(0).getLastName());
        assertEquals("Mokoena", sorted.get(1).getLastName());
        assertEquals("Zulu", sorted.get(2).getLastName());
    }

    @Test
    public void testSortPatientsById() throws Exception {
        registerOutpatient("P020", "Zoe", "Zulu");
        registerOutpatient("P011", "Amy", "Adams");
        registerOutpatient("P015", "Ben", "Mokoena");

        List<Patient> sorted = hospitalSystem.getPatientsSortedById();
        assertEquals("P011", sorted.get(0).getPatientId());
        assertEquals("P015", sorted.get(1).getPatientId());
        assertEquals("P020", sorted.get(2).getPatientId());
    }

    @Test
    public void testOnlyInpatientsCanBeAllocatedABed() throws Exception {
        registerOutpatient("P030", "Outie", "Patient");
        assertThrows(BedNotAvailableException.class, () -> hospitalSystem.allocateBed("P030", "B10"));
    }
}
