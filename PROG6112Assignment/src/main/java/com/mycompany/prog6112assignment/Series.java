/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prog6112assignment;

/**
 *
 * @author lab_services_student
 */


import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    public static ArrayList<SeriesModel> seriesList = new ArrayList<>(); //(Oracle, 2025)
    private static final Scanner input = new Scanner(System.in);

    // Capture new series
    public static void CaptureSeries() {
        System.out.print("Enter Series ID: ");//(W3Schools, 2025)
        String id = input.nextLine();

        System.out.print("Enter Series Name: ");//(W3Schools, 2025)
        String name = input.nextLine();

        int age = 0;
        while (true) {
            try {
                System.out.print("Enter Age Restriction (2–18): ");//(W3Schools, 2025)
                age = Integer.parseInt(input.nextLine());
                if (age >= 2 && age <= 18) break;
                else System.out.println("Invalid! Age must be between 2 and 18.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");//(W3Schools, 2025)
            }
        }

        System.out.print("Enter Number of Episodes: ");
        int episodes = Integer.parseInt(input.nextLine());//(Oracle, 2025)

        seriesList.add(new SeriesModel(id, name, age, episodes)); //(Oracle, 2025)
        System.out.println(" Series details successfully saved!");//(Oracle, 2025)
    }

    // Search
    public static void SearchSeries() {
        System.out.print("Enter Series ID to search: ");
        String id = input.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.println("Series Found:\n" + s);//(Oracle, 2025)
                return;
            }
        }
        System.out.println(" No series data could be found.");//(Oracle, 2025)
    }

    // Update
    public static void UpdateSeries() {
        System.out.print("Enter Series ID to update: ");//(Oracle, 2025)
        String id = input.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.print("Enter New Series Name: ");//(Oracle, 2025)
                s.SeriesName = input.nextLine();

                while (true) {
                    try {
                        System.out.print("Enter New Age Restriction (2–18): ");
                        s.SeriesAge = Integer.parseInt(input.nextLine());
                        if (s.SeriesAge >= 2 && s.SeriesAge <= 18) break;
                        else System.out.println("Invalid! Age must be between 2 and 18.");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input! Please enter a number.");//(Oracle, 2025)
                    }
                }

                System.out.print("Enter New Number of Episodes: ");
                s.SeriesNumberOfEpisodes = Integer.parseInt(input.nextLine());//(Oracle, 2025)

                System.out.println(" Series successfully updated!");
                return;
            }
        }
        System.out.println(" Series not found!");//(Oracle, 2025)
    }

    // Delete
    public static void DeleteSeries() {
        System.out.print("Enter Series ID to delete: ");//(Oracle, 2025)
        String id = input.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.print("Are you sure you want to delete this series? (Y/N): ");
                String confirm = input.nextLine();//(Oracle, 2025)
                if (confirm.equalsIgnoreCase("Y")) {
                    seriesList.remove(s);//(Oracle, 2025)
                    System.out.println(" Series successfully deleted!");
                } else {
                    System.out.println(" Delete cancelled.");//(Oracle, 2025)
                }
                return;
            }
        }
        System.out.println(" Series not found!");//(Oracle, 2025)
    }

    // Report
    public static void SeriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println(" No series available.");
        } else {
            System.out.println("\n=== SERIES REPORT ===");
            for (SeriesModel s : seriesList) {
                System.out.println(s);//(Oracle, 2025)
            }
        }
    }

    // Exit
    public static void ExitSeriesApplication() {
        System.out.println("Exiting application... Goodbye!");//(W3Schools, 2025)
        System.exit(0);//(W3Schools, 2025)
    }
}

/*
*Reference List:
 * ----------------------------
 *
 * W3Schools, 2025. Java Tutorial. W3Schools. [Online].
 * Available at: https://www.w3schools.com/java/
 * [Accessed 20 August 2025].
 *
 * Oracle, 2025. The Java Tutorials. Oracle.
   Available at: https://docs.oracle.com/javase/tutorial/
   [Accessed 21 August 2025]
 */
    

