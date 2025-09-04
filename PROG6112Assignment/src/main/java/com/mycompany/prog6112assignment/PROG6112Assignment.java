package com.mycompany.prog6112assignment;

import java.util.Scanner;

public class PROG6112Assignment {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
             //Displays the welcome screen
        System.out.println("LATEST SERIES - 2025");//(W3Schools, 2025)
        System.out.println("***********************************");//(W3Schools, 2025)
        System.out.print("Enter (1) to launch menu or any other key to exit: ");//(W3Schools, 2025)
        String choice = scanner.nextLine();//(W3Schools, 2025)
            
        //// If the user does not enter "1", it will exit the application
        if (!choice.equals("1")) {
            System.out.println("Exiting application... Goodbye!");//(W3Schools, 2025)
            return;
        }

        while (true) {
            displayMenu();
            System.out.print("Choose an option: ");
            String option = scanner.nextLine();

            switch (option) {
                case "1" -> Series.CaptureSeries();//(W3Schools, 2025)
                case "2" -> Series.SearchSeries();//(W3Schools, 2025)
                case "3" -> Series.UpdateSeries();//(W3Schools, 2025)
                case "4" -> Series.DeleteSeries();//(W3Schools, 2025)
                case "5" -> Series.SeriesReport();//(W3Schools, 2025)
                case "6" -> Series.ExitSeriesApplication();//(W3Schools, 2025)
                default -> System.out.println(" Invalid choice. Try again.");//(W3Schools, 2025)
            }
        }
    }
                //// Method to display the main menu options to the user
    public static void displayMenu() {
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Capture a new series.");
        System.out.println("(2) Search for a series.");
        System.out.println("(3) Update series .");
        System.out.println("(4) Delete a series.");
        System.out.println("(5) Print series report - 2025.");
        System.out.println("(6) Exit Application.");
    } //(W3Schools, 2025)
}
/*
*Reference List:
 * ----------------------------
 * W3Schools, 2025. Java Tutorial. W3Schools. [Online].
 * Available at: https://www.w3schools.com/java/
 * [Accessed 20 August 2025].
 */
 