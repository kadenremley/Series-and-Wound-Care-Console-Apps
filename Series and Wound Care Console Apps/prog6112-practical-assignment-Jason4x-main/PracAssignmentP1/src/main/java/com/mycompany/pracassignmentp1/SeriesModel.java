/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pracassignmentp1;

/*

‌GeeksforGeeks (2021). Getter and Setter in Java. [online] GeeksforGeeks. Available at: https://www.geeksforgeeks.org/java/getter-and-setter-in-java/. [Accessed 28 Aug. 2025]

GeeksforGeeks (2017). Java Constructors. [online] GeeksforGeeks. Available at: https://www.geeksforgeeks.org/java/constructors-in-java/. [Accessed 29 Aug. 2025]

‌GeeksforGeeks (2016). Overriding in Java. [online] GeeksforGeeks. Available at: https://www.geeksforgeeks.org/java/overriding-in-java/. [Accessed 29 Aug. 2025]

‌GeeksforGeeks (2021). The @Override Annotation in Java. [online] GeeksforGeeks. Available at: https://www.geeksforgeeks.org/java/the-override-annotation-in-java/. [Accessed 30 Aug. 2025]

*/
public class SeriesModel extends SeriesApp
{
    //Declaring my text variables inside this class so that it is publically accessible to store the respective input
    public String SeriesID;
    public String SeriesName;
    public String SeriesAge;
    public String SeriesNumberOfEpisodes;

    //Created a constructor for my text variables
    public SeriesModel(String SeriesID, String SeriesName, String SeriesAge, String SeriesNumberOfEpisodes) 
    {
        this.SeriesID = SeriesID;
        this.SeriesName = SeriesName;
        this.SeriesAge = SeriesAge;
        this.SeriesNumberOfEpisodes = SeriesNumberOfEpisodes;
    }
    
    //Coding my Getter meothds that returns the value of the variable
    public String getSeriesID() 
    { 
        return SeriesID; 
    }
    
    public String getSeriesName() 
    { 
        return SeriesName; 
    }
    
    public String getSeriesAge() 
    { 
        return SeriesAge; 
    }
    
    public void setSeriesAge(String age) 
    { 
        this.SeriesAge = age; 
    }
    
    public String getSeriesEpisodes() 
    { 
        return SeriesNumberOfEpisodes; 
    }
    
    //Creating an overridden method to replace a method from the parent class
    @Override
    public String toString() 
    {
        //Returning the users input with the respective headings when searching for a series or seeing the series report
        return "SeriesID: " + SeriesID 
                + "\nName: " + SeriesName 
                + "\nAge Restriction: " + SeriesAge 
                + "\nEpisodes: " + SeriesNumberOfEpisodes;
    }
}
