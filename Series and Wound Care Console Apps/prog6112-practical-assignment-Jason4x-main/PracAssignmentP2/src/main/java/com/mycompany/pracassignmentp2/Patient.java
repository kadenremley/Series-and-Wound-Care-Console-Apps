/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pracassignmentp2;

/*

‌GeeksforGeeks (2021). Getter and Setter in Java. [online] GeeksforGeeks. Available at: https://www.geeksforgeeks.org/java/getter-and-setter-in-java/. [Accessed 31. 2025]

GeeksforGeeks (2017). Java Constructors. [online] GeeksforGeeks. Available at: https://www.geeksforgeeks.org/java/constructors-in-java/. [Accessed 31 Aug. 2025]

‌GeeksforGeeks (2016). Overriding in Java. [online] GeeksforGeeks. Available at: https://www.geeksforgeeks.org/java/overriding-in-java/. [Accessed 1 Sep. 2025]

‌GeeksforGeeks (2021). The @Override Annotation in Java. [online] GeeksforGeeks. Available at: https://www.geeksforgeeks.org/java/the-override-annotation-in-java/. [Accessed 1 Sep. 2025]

*/
public class Patient extends WoundCareApp
{

    //Declaring my text variables inside this class so that it is publically accessible to store the respective input
    public String PatientID;
    public String PatientName;
    public int PatientAge;
    public String PatientMedicalAid;
    public String WoundLocation;
    public String WoundSize;
    public String PatientAddress;
    public int woundcareTime;        
    public int PatientVisits;
    private double PatientTotalPayment;
    public String PatientNurse;

    //Created a constructor for my text variables
    public Patient(String PatientID, String PatientName, int PatientAge, String PatientMedicalAid,
                   String WoundLocation, String WoundSize, String PatientAddress,
                   int woundcareTime, int PatientVisits, double PatientTotalPayment, String PatientNurse) 
    {
        this.PatientID = PatientID;
        this.PatientName = PatientName;
        this.PatientAge = PatientAge;
        this.PatientMedicalAid = PatientMedicalAid;
        this.WoundLocation = WoundLocation;
        this.WoundSize = WoundSize;
        this.PatientAddress = PatientAddress;
        this.woundcareTime = woundcareTime;
        this.PatientVisits = PatientVisits;
        this.PatientTotalPayment = PatientTotalPayment;
        this.PatientNurse = PatientNurse;
    }

    // Fees calculation (example: R20 per minute of wound care × visits)
    public double calculatePatientTotalPayment() 
    {
        PatientTotalPayment = woundcareTime * PatientVisits * 20.0;
        return PatientTotalPayment;
    }

    //Getter method so we can access the stored payment later
    public double getPatientTotalPayment() 
    {
        return PatientTotalPayment;
    }

    //Method Adds visit and recalculate payment
    public void addVisit() 
    {
        PatientVisits++;
        calculatePatientTotalPayment();
    }
    
    //Overridden annotation method to replace a method from the parent class
    @Override
public String toString() 
{
    return "\n--- PATIENT INFORMATION ---" +
           "\nPatient ID: " + PatientID +
           "\nName: " + PatientName +
           "\nAge: " + PatientAge +
           "\nMedical Aid: " + PatientMedicalAid +
           "\nWound Location: " + WoundLocation +
           "\nWound Size: " + WoundSize +
           "\nAddress: " + PatientAddress +
           "\nWound Care Time: " + woundcareTime + " minutes" +
           "\nVisits: " + PatientVisits +
           "\nTotal Fees: R" + getPatientTotalPayment() +
           "\nAssigned Nurse: Kaden Jason Remley" +
           "\n----------------------------";
}

}