/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package com.mycompany.assignment1prog1b;


public enum PatientCategory {

    INPATIENT("Inpatient"),
    OUTPATIENT("Outpatient"),
    EMERGENCY("Emergency");

    private final String displayName;

    PatientCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    
    public static PatientCategory fromChoice(int choice) {
        switch (choice) {
        case 1: return INPATIENT;
        case 2:return OUTPATIENT;
        case 3:return EMERGENCY;
        default: throw new IllegalArgumentException("Invalid patient category choice: " + choice);
     }
    }

    @Override
    public String toString() {
        return displayName;
 }
}
