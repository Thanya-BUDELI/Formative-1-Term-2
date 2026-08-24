/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment1prog1b;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class HospitalSystem {

    private final List<Patient> patients;
    private final Ward ward;

    //usng constructors
    public HospitalSystem() {
    this.patients = new ArrayList<>();
    this.ward = new Ward();
    }

    public Ward getWard() {
    return ward;
    }

    public List<Patient> getPatients() {
     return patients;
    }

    //Patient Management
    public void registerPatient(Patient patient) throws DuplicatePatientIdException {
        if (findPatientById(patient.getPatientId()) != null) {
        throw new DuplicatePatientIdException(
        "A patient with ID " + patient.getPatientId() + " already exists.");
     }
     patients.add(patient);
    }

    public Patient findPatientById(String patientId) {
        if (patientId == null) {
        return null;
        }
      for (Patient patient : patients) {
         if(patient.getPatientId().equalsIgnoreCase(patientId)) {
         return patient;
            }
     }
        return null;
    }

    public Patient searchPatient(String patientId) throws PatientNotFoundException {
        Patient patient = findPatientById(patientId);
        if (patient == null) {
            throw new PatientNotFoundException("No patient found with ID " + patientId);
      }
      return patient;
    }

    public void deletePatient(String patientId) throws PatientNotFoundException {
        Patient patient = searchPatient(patientId);
        if (patient instanceof Inpatient) {
            Inpatient inpatient = (Inpatient) patient;
            if (inpatient.hasBed()) {
           try {
                    ward.releaseBed(inpatient.getBedNumber());
       } catch (BedNotAvailableException e) {
                    //bed was already free, nothing further to do
                }
          }
      }
        patients.remove(patient);
    }

    public void displayAllPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }
        System.out.println(" All Registered Patients");
        for (Patient patient : patients) {
            patient.displayDetails();
            System.out.println("-----------------------------");
     }
    }

    // Bed Management 
    public void allocateBed(String patientId, String bedId)
         throws PatientNotFoundException, BedNotAvailableException {
        Patient patient = searchPatient(patientId);
        if (!(patient instanceof Inpatient)) {
            throw new BedNotAvailableException("Only Inpatients may be allocated a hospital bed.");
        }
        Inpatient inpatient = (Inpatient) patient;
        if (inpatient.hasBed()) {
         throw new BedNotAvailableException(
         "Patient " + patientId + " already occupies bed " + inpatient.getBedNumber());
        }
        ward.allocateBed(bedId, inpatient);
    }

    public void releaseBed(String patientId)
            throws PatientNotFoundException, BedNotAvailableException {
        Patient patient = searchPatient(patientId);
        if (!(patient instanceof Inpatient)) {
            throw new BedNotAvailableException("Only Inpatients can have a bed released.");
        }
        Inpatient inpatient = (Inpatient) patient;
        if (!inpatient.hasBed()) {
            throw new BedNotAvailableException("Patient " + patientId + " does not currently occupy a bed.");
        }
        ward.releaseBed(inpatient.getBedNumber());
    }

    // getters for Reports 
    public int getTotalPatients() {
        return patients.size();
    }

    public int getTotalOccupiedBeds() {
        return ward.getOccupiedBedCount();
    }

    public double getWardOccupancyPercentage() {
        return ward.getOccupancyPercentage();
    }

    public List<Patient> getPatientsSortedBySurname() {
        List<Patient> sorted = new ArrayList<>(patients);
        sorted.sort(Comparator.comparing(Patient::getLastName, String.CASE_INSENSITIVE_ORDER));
        return sorted;
    }

    public List<Patient> getPatientsSortedById() {
        List<Patient> sorted = new ArrayList<>(patients);
        sorted.sort(Comparator.comparing(Patient::getPatientId, String.CASE_INSENSITIVE_ORDER));
        return sorted;
 }
}
