/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment1prog1b;

import java.util.LinkedHashMap;
import java.util.Map;


public class Ward {

    public static final int ROWS = 4;
    public static final int COLUMNS = 5;
    public static final int TOTAL_BEDS = ROWS * COLUMNS;

    //2d array holding the layout of bed IDs, e.g. B01 B02 B03 B04 B05
    private final String[][] bedLayout;

    
    private final Map<String, Inpatient> bedAssignments;

    public Ward() {
        bedLayout = new String[ROWS][COLUMNS];
        bedAssignments = new LinkedHashMap<>();

        int bedCounter = 1;
        for (int row = 0; row < ROWS; row++) {
         for (int col = 0; col < COLUMNS; col++) {
             String bedId = String.format("B%02d", bedCounter);
           bedLayout[row][col] = bedId;
           bedAssignments.put(bedId, null);
           bedCounter++;
         }
     }
    }

    public boolean isValidBed(String bedId) {
        return bedId != null && bedAssignments.containsKey(bedId.toUpperCase());
    }

    public boolean isBedAvailable(String bedId) {
        return isValidBed(bedId) && bedAssignments.get(bedId.toUpperCase()) == null;
    }

    public void allocateBed(String bedId, Inpatient patient) throws BedNotAvailableException {
        if (bedId == null || !isValidBed(bedId)) {
            throw new BedNotAvailableException("Bed " + bedId + " does not exist in this ward.");
        }
        String key = bedId.toUpperCase();
        if (!isBedAvailable(key)) {
            throw new BedNotAvailableException("Bed " + key + " is already occupied.");
        }
        bedAssignments.put(key, patient);
        patient.setBedNumber(key);
    }

    public void releaseBed(String bedId) throws BedNotAvailableException {
        if (bedId == null || !isValidBed(bedId)) {
            throw new BedNotAvailableException("Bed " + bedId + " does not exist in this ward.");
        }
        String key = bedId.toUpperCase();
        Inpatient patient = bedAssignments.get(key);
        if (patient == null) {
            throw new BedNotAvailableException("Bed " + key + " is already empty.");
        }
        patient.setBedNumber(null);
        bedAssignments.put(key, null);
    }

    public int getOccupiedBedCount() {
       int count = 0;
      for (Inpatient patient : bedAssignments.values()) {
       if (patient != null) {
           count++;
     }
     }
        return count;
    }

    public int getAvailableBedCount() {
        return TOTAL_BEDS - getOccupiedBedCount();
    }

    public double getOccupancyPercentage() {
        return (getOccupiedBedCount() * 100.0) / TOTAL_BEDS;
    }

    public Inpatient getPatientInBed(String bedId) {
        if (bedId == null) {
            return null;
     }return bedAssignments.get(bedId.toUpperCase());
    }

    public void displayWardLayout() {
        System.out.println("\n--- Ward Layout (each bed shown as ID:status) ---");
        for (int row = 0; row < ROWS; row++) {
       StringBuilder line = new StringBuilder();
      for (int col = 0; col < COLUMNS; col++) {
       String bedId = bedLayout[row][col];
      String status = bedAssignments.get(bedId) == null ? "Available" : "Occupied";
      line.append(String.format("[%s:%s] ", bedId, status));
     }
     System.out.println(line.toString());
     }
    }

    public void displayAvailableBeds() {
    System.out.println("\n--- Available Beds ---");
    boolean any = false;
     for (int row = 0; row < ROWS; row++) {
     for (int col = 0; col < COLUMNS; col++) {
        String bedId = bedLayout[row][col];
        if (bedAssignments.get(bedId) == null) {
         System.out.println(bedId);
           any = true;
          }
         }
        }
      if (!any) {
       System.out.println("No beds available.");
     }
    }

    public void displayOccupiedBeds() {
        System.out.println("\n--- Occupied Beds ---");
        boolean any = false;
        for (int row = 0; row < ROWS; row++) {
         for (int col = 0; col < COLUMNS; col++) {
          String bedId = bedLayout[row][col];
       Inpatient patient = bedAssignments.get(bedId);
      if (patient != null) {
        System.out.println(bedId + " -> " + patient.getFirstName() + " "
         + patient.getLastName() + " (ID: " + patient.getPatientId() + ")");
           any = true;
       }
      }
    }
        if (!any) {
            System.out.println("No beds occupied.");
        }
    }
}
