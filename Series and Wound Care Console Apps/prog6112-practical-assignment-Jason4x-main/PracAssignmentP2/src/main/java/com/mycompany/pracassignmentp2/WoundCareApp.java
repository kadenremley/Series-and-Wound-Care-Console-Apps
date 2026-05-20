/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pracassignmentp2;
import java.util.Scanner;
import java.util.ArrayList;

/*

GeeksforGeeks (2016). Scanner Class in Java. [online] GeeksforGeeks. Available at: https://www.geeksforgeeks.org/java/scanner-class-in-java/. [Accessed 1 Sep. 2025]

‌GeeksforGeeks (2016). ArrayList in Java. [online] GeeksforGeeks. Available at: https://www.geeksforgeeks.org/java/arraylist-in-java/.[Accessed 2 Sep. 2025]

‌GeeksforGeeks (2018). JavaScript ifelse. [online] GeeksforGeeks. Available at: https://www.geeksforgeeks.org/javascript/javascript-if-else/ [Accessed 2 Sep. 2025].

*/
public class WoundCareApp 
{

    //Method creating Patient Array list
    public static ArrayList<Patient> patientList = new ArrayList<>();

    public static void main(String[] args) 
    {
        //creating a Scanner object to read and store input
        Scanner scanner = new Scanner(System.in);

        System.out.println("===WELCOME TO CONSULTUS NURSING SERVICES==="
                + "\n*************************************"
                + "\nEnter 1 to launch menu or any other key to exit.");

        //Calls next line so that the user can type their response in the console
        String input = scanner.nextLine();

        //Using If-Else Code Block to determine if the user wants to continue to the Main Menu or exit the app
        if (input.equals("1")) 
        {
            showMainMenu();  
        } 
        
        else 
        {
            System.out.println("Exiting application. It's never 'Goodbye !' but always, SEE YOU SOON !");
            System.exit(0);
        }

        scanner.close();
    }

    //Method that illustrates the Main Menu with all its options for the user to choose from
    public static void showMainMenu() 
    {
        Scanner scanner = new Scanner(System.in); 
        
        //Creating a switch called "running" that starts with the "true" position
        boolean running = true;

        //Creating a while loop so that it keeps showing menu options until the user wants to exit
        while (running) 
        {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture new Patient.");
            System.out.println("(2) Search for Patient.");
            System.out.println("(3) Update Patient Information.");
            System.out.println("(4) Delete a Patient.");
            System.out.println("(5) Print Patient report - 2025.");
            System.out.println("(6) Exit Application.");

            String choice = scanner.nextLine();

            switch (choice) 
            {
                case "1" -> captureNewPatient();
                case "2" -> searchPatient();
                case "3" -> updatePatientInformation();
                case "4" -> deletePatient();
                case "5" -> printReport();
                case "6" -> 
                {
                    System.out.println("Exiting CONSULTUS NURSING SERVICES. SEE YOU SOON !");
                    running = false;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    //Coding method to capture a new Patient and store the inputs from the user
    public static void captureNewPatient() 
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\nCAPTURE A NEW PATIENT"
                           + "\n*************************************");

        //Creating variable for Patient ID
        String id;
        while (true) 
        {
            System.out.print("Enter Patient ID (P followed by 3 digits only): ");
            id = scanner.nextLine();

            if (id.matches("P\\d{3}")) break;
            System.out.println("Invalid ID! Please enter 'P' followed by 3 digits (e.g., P001).");
        }

        //Allows user to enter the full name of the Patient
        System.out.print("Enter Patient Full Name: ");
        String name = scanner.nextLine();

        //Creating variable for Patient age
        int age;
        while (true) 
        {
            System.out.print("Enter Patient Age: ");
            String ageInput = scanner.nextLine();
            
            //If-Else Code Block that only allows the user to enter the age as a number
            if (ageInput.matches("\\d+")) 
            {
                age = Integer.parseInt(ageInput);
                break;
            }
            
            System.out.println("Invalid input! Age must be a number.");
        }

        //Allows user to enter Patients Medical Aid
        System.out.print("Enter Patient's Medical Aid: ");
        String medicalAid = scanner.nextLine();

        //Allows the user to enter tha Patients Wound Location
        System.out.print("Enter Patient's Wound Location: ");
        String woundLocation = scanner.nextLine();

        //Allows the user to enter the Patients Wound Size
        System.out.print("Enter Patient's Wound Size (cm): ");
        String woundSize = scanner.nextLine();

        //Method for the Time taken by the nurse for the Patients wound care
        int woundcareTime;
        while (true) 
        {
            System.out.print("Enter Patient's Wound Care Time (in minutes): ");
            String timeInput = scanner.nextLine();
            
            if (timeInput.matches("\\d+")) 
            {
                woundcareTime = Integer.parseInt(timeInput);
                break;
            }
            
            System.out.println("Invalid input! Wound care time must be a number.");
        }

        //Allows user to enter the Patients Address
        System.out.print("Enter Patient's Address: ");
        String address = scanner.nextLine();

        // Initially there are 0 visits
        Patient newPatient = new Patient(id, name, age, medicalAid, woundLocation, woundSize, 
                                         address, woundcareTime, 0, 0, "");
        patientList.add(newPatient);

        //Immediately adds a visit so that fees are calculated
        newPatient.addVisit();

        //Shows the calculated fees but method is hidden
        System.out.println("Patient processed successfully !!!");
        System.out.println("Patient's fees are R" + newPatient.getPatientTotalPayment());
    }

    //Method that allows the user to search for a captured Patient
    public static void searchPatient() 
    {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("\nEnter Patient Name to search: ");
        String searchName = scanner.nextLine();

        for (Patient p : patientList) 
        {
            //If-Else Code Block that makes sure the searched name and captured name are the same to find the patient
            if (p.PatientName.equalsIgnoreCase(searchName)) 
            {
                System.out.println("Patient Found !" + "\n" + p);
                return;
            }
        }
        
        //If Patient is not found, this message is displayed
        System.out.println("This Patient's name was not found!");
    }
    
    //Method that allows the user to update the Patients Medical Aid information
    public static void updatePatientInformation() 
    {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("\nEnter Patient ID to update Medical Aid: ");
        String id = scanner.nextLine();

        for (Patient s :patientList) 
        {
            if (s.PatientID.equals(id)) 
            {
                System.out.print("Enter new Medical Aid: ");
                s.PatientMedicalAid = scanner.nextLine();
                System.out.println("Patient updated successfully!");
                return;
            }
        }
        System.out.println("Patient WAS not found.");
    }
    
    //Method that allows the user to delete a captured patient
    public static void deletePatient() 
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("\nEnter Patient ID to delete: ");
        String id = scanner.nextLine();

        for (int i = 0; i < patientList.size(); i++) 
        {
            Patient s = patientList.get(i);

            if (s.PatientID.equals(id)) 
            {
                System.out.print("Are you sure you want to delete this Patient from the system? Enter Y (yes) to delete: ");
                String confirm = scanner.nextLine();

                if (confirm.equalsIgnoreCase("Y")) 
                {
                    patientList.remove(i);
                    System.out.println("Patient WAS deleted successfully!");
                } 
                else 
                {
                    System.out.println("Deleting process cancelled.");
                }
                return; 
            }
        }

        System.out.println("Patient NOT found.");
    
    }
    
    //Method that allows user to see the full list of Patients that were captured
    public static void printReport() 
    {
        System.out.println("\n=== SERIES REPORT - 2025 ===");
        
        if (patientList.isEmpty()) 
        {
            System.out.println("No Patients captured as yet.");
        } 
        
        else 
        {
            for (Patient s : patientList) 
            {
                System.out.println(s);
            }
        }
    
    }
}