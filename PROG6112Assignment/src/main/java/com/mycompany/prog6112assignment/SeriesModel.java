/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prog6112assignment;

/**
 *
 * @author lab_services_student
 */
/**
 * SeriesModel class represents a single TV series object.
 * Stores the details of a series such as
 * ID, name, age restriction, and number of episodes.
 */
public class SeriesModel {
     public String SeriesId;//(W3Schools, 2025)
    public String SeriesName;//(W3Schools, 2025)
    public int SeriesAge;//(W3Schools, 2025)
    public int SeriesNumberOfEpisodes;//(W3Schools, 2025)

    public SeriesModel(String id, String name, int age, int episodes) {
        this.SeriesId = id; //(W3Schools, 2025)
        this.SeriesName = name;//(W3Schools, 2025)
        this.SeriesAge = age;//(W3Schools, 2025)
        this.SeriesNumberOfEpisodes = episodes; //(W3Schools, 2025)
    }

    @Override
    public String toString() {
        return "Series ID: " + SeriesId +
               "\nSeries Name: " + SeriesName +
               "\nAge Restriction: " + SeriesAge +
               "\nNumber of Episodes: " + SeriesNumberOfEpisodes + "\n";
    } //(W3Schools, 2025)
}

/*
*Reference List:
 * ----------------------------
 * W3Schools, 2025. Java Tutorial. W3Schools. [Online].
 * Available at: https://www.w3schools.com/java/
 * [Accessed 20 August 2025].
 */