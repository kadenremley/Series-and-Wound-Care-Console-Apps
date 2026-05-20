/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pracassignmentp1;
import java.util.Scanner;
import java.util.ArrayList;

/*

GeeksforGeeks (2016). Scanner Class in Java. [online] GeeksforGeeks. Available at: https://www.geeksforgeeks.org/java/scanner-class-in-java/. [Accessed 26 Aug. 2025]

‌GeeksforGeeks (2016). ArrayList in Java. [online] GeeksforGeeks. Available at: https://www.geeksforgeeks.org/java/arraylist-in-java/.[Accessed 28 Aug. 2025]

‌GeeksforGeeks (2018). JavaScript ifelse. [online] GeeksforGeeks. Available at: https://www.geeksforgeeks.org/javascript/javascript-if-else/ [Accessed 28 Aug. 2025].

*/

public class SeriesApp
{
    //creating my array list
    static ArrayList<SeriesModel> seriesList = new ArrayList<>();

    public static void main(String[] args) 
    {
        //creating a Scanner object to read and store input
        Scanner scanner = new Scanner(System.in);

        //Creating the Main Menu for my TV Series App
        System.out.println("LATEST TV SERIES - 2025"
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
            //If user doesnt not press "1", it exits the app saying "Goodbye !"
            System.out.println("Exiting application. Goodbye !");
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
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction.");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025.");
            System.out.println("(6) Exit Application.");

            String choice = scanner.nextLine();

            switch (choice) 
            {
                case "1" -> Series.captureNewSeries();
                case "2" -> Series.searchSeries();
                case "3" -> Series.updateSeries();
                case "4" -> Series.deleteSeries();
                case "5" -> Series.printReport();
                case "6" -> 
                {
                    System.out.println("Exiting program. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}