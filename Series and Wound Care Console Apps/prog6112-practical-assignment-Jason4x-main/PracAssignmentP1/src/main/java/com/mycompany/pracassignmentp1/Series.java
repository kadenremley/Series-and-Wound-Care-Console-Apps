/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pracassignmentp1;

import static com.mycompany.pracassignmentp1.SeriesApp.seriesList;
import java.util.Scanner;

/*

‌GeeksforGeeks (2018). JavaScript ifelse. [online] GeeksforGeeks. Available at: https://www.geeksforgeeks.org/javascript/javascript-if-else/ [Accessed 28 Aug. 2025].

Java Programming Ninth Addition (2019). Chapter 3 - Using Methods, Classes, and Objects. [online]
Available at: https://research-ebsco-com.ezproxy.iielearn.ac.za/c/tcmqxj/ebook-viewer/pdf/bxzz5dmq3b/page/pp_111?location=https%25253A%25252F%25252Fresearch-ebsco-com.ezproxy.iielearn.ac.za%25252Fc%25252Ftcmqxj%25252Fsearch%25252Fdetails%25252Fbxzz5dmq3b%25253Fdb%25253Dnlebk&auth-callid=cf5e8ca2-1bfa-9cf3-b722-8d46adb59706 [Accessed 28 Aug. 2025]

*/

public class Series extends SeriesApp
{
    //Coding method to capture a new series and store the inputs from the user
    public static void captureNewSeries() 
    {
    
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\nCAPTURE A NEW SERIES"
            + "\n*************************************");

        String id;
        while (true) 
    
        {
        System.out.print("Enter Series ID (3 digits only): ");
        id = scanner.nextLine();
        
        if (id.matches("\\d{3}")) 
        {
            break;
        } 
        else 
        {
            System.out.println("Invalid ID! Please enter exactly 3 digits (e.g., 001).");
        }
    }

    System.out.print("Enter Series Name: ");
    String name = scanner.nextLine();

    int age;
    while (true) 
    {
        //The age restriction for a tv series can only be in number and between 2 and 18
        System.out.print("Enter Age Restriction (between 2 and 18): ");
        String ageInput = scanner.nextLine();

        if (ageInput.matches("\\d+")) 
        { 
            //Takes the text that the user typed, turns it into a number, and saves it in the variable 'age'
            age = Integer.parseInt(ageInput);
            
            //Coding an If-Else Code Block for the Age Restriction
            if (age >= 2 && age <= 18) 
            {
                break;
            }
        }
        
        //Gives the user another chance to type in a correct age restriction for the series
        System.out.println("You have entered an incorrect Series Age Restriction! Must be a number between 2 and 18."
                + "\nPlease re-enter the Series Age Restriction >> ");
    }

    //Declaring variable int
    int episodes;
    while (true) 
    {
        System.out.print("Enter Number of Episodes: ");
        String epInput = scanner.nextLine();

        //Creating an If-Else Code Block to only allow the user to type in the number of episodes in the series
        if (epInput.matches("\\d+")) 
        {
            //Turns the text into a number and save it in the variable episodes
            episodes = Integer.parseInt(epInput);
            break;
        } 
        
        else 
        {
            System.out.println("Invalid input! Please enter numbers only.");
        }
    }

    //Stores new series 
    SeriesModel newSeries = new SeriesModel(id, name, String.valueOf(age), String.valueOf(episodes));
    seriesList.add(newSeries);

    System.out.println("Series processed successfully !!!");
}

public static void searchSeries() 
{
    Scanner scanner = new Scanner(System.in);
    System.out.print("\nEnter Series Name to search: ");
    String searchName = scanner.nextLine();

    for (SeriesModel s : seriesList) 
    {
        if (s.SeriesName.equalsIgnoreCase(searchName)) 
        {
            System.out.println("Series Found !" + "\n" + s);
            return;
        }
    }
    System.out.println("This Series Name was not found!");
}


    public static void updateSeries() 
    {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("\nEnter Series ID to update age restriction: ");
        String id = scanner.nextLine();

        for (SeriesModel s : seriesList) 
        {
            if (s.SeriesID.equals(id)) 
            {
                System.out.print("Enter new Age Restriction: ");
                s.SeriesAge = scanner.nextLine();
                System.out.println("Series updated successfully!");
                return;
            }
        }
        System.out.println("Series not found.");
    }

    public static void deleteSeries() 
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("\nEnter Series ID to delete: ");
        String id = scanner.nextLine();

        for (int i = 0; i < seriesList.size(); i++) 
        {
            SeriesModel s = seriesList.get(i);

            if (s.SeriesID.equals(id)) 
            {
                System.out.print("Are you sure you want to delete this series from the system? Enter Y (yes) to delete: ");
                String confirm = scanner.nextLine();

                if (confirm.equalsIgnoreCase("Y")) 
                {
                    seriesList.remove(i);
                    System.out.println("Series WAS deleted successfully!");
                } 
                else 
                {
                    System.out.println("Deleting process cancelled.");
                }
                return; 
            }
        }

        System.out.println("Series not found.");
    }

    public static void printReport() 
    {
        System.out.println("\n=== SERIES REPORT - 2025 ===");
        
        if (seriesList.isEmpty()) 
        {
            System.out.println("No series captured yet.");
        } 
        
        else 
        {
            for (SeriesModel s : seriesList) 
            {
                System.out.println(s);
            }
        }
    }
    
}
