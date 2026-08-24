/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment1prog1b;


public class Inpatient extends Patient {
    //declarations
    private int wardNumber;
    private String bedNumber;

    //a constructor that holds the patient details
    public Inpatient(String patientId,
            String firstName,
            String lastName,
            int age,
            String gender,
            String medicalCondition,
            int wardNumber) {

        //calling super() to initialise the inherited attributes from Patient
        super(patientId, firstName, lastName, age, gender, medicalCondition,
                PatientCategory.INPATIENT);

        this.wardNumber = wardNumber;
        //no bed is assigned when the inpatient is first registered
        this.bedNumber = null;
    }

    public int getWardNumber() {
        return wardNumber;
    }

    public void setWardNumber(int wardNumber) {
        this.wardNumber = wardNumber;
    }

    public String getBedNumber() {
        return bedNumber;
    }

    public void setBedNumber(String bedNumber) {
        this.bedNumber = bedNumber;
    }

    public boolean hasBed() {
        return bedNumber != null;
    }

    //overriding displayDetails() to also show the ward and bed information
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Ward Number: " + wardNumber);
        System.out.println("Bed Number: " + (bedNumber != null ? bedNumber : "Not Allocated"));
    }
}
