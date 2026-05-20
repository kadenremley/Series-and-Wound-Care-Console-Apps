/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pracassignmentp1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SeriesTest 
{

    private SeriesApp service;

    @BeforeEach
    void setup() 
    {
        SeriesApp.seriesList.clear();

        SeriesApp.seriesList.add(new SeriesModel("103", "Home Cooking", "10", "20"));
        SeriesApp.seriesList.add(new SeriesModel("102", "Bargain Hunters", "10", "8"));

        service = new SeriesApp();
    }

    private SeriesModel SearchSeries(String id) 
    {
        for (SeriesModel s : SeriesApp.seriesList) 
        {
            if (s.getSeriesID().equals(id)) 
                return s;
        }
        return null;
    }

    private boolean UpdateSeries(String id, String name, int age, int episodes) 
    {
        SeriesModel s = SearchSeries(id);
        if (s != null) 
        {
            s.SeriesName = name;
            s.SeriesAge = String.valueOf(age);
            s.SeriesNumberOfEpisodes = String.valueOf(episodes);
            return true;
        }
        return false;
    }

    private boolean DeleteSeries(String id) 
    {
        SeriesModel s = SearchSeries(id);
        if (s != null) 
        {
            SeriesApp.seriesList.remove(s);
            return true;
        }
        return false;
    }

    @Test
    public void TestSearchSeries() 
    {
        SeriesModel s = SearchSeries("103");
        assertNotNull(s);
        assertEquals("Home Cooking", s.getSeriesName());
        assertEquals("10", s.getSeriesAge());
        assertEquals("20", s.getSeriesEpisodes());
    }

    @Test
    public void TestSearchSeries_SeriesNotFound() 
    {
        assertNull(SearchSeries("999"));
    }

    @Test
    public void TestUpdateSeries() 
    {
        assertTrue(UpdateSeries("102", "Bargain Hunters 2025", 8, 12));
        SeriesModel s = SearchSeries("102");
        assertNotNull(s);
        assertEquals("Bargain Hunters 2025", s.getSeriesName());
        assertEquals("8", s.getSeriesAge());
        assertEquals("12", s.getSeriesEpisodes());
    }

    @Test
    public void TestDeleteSeries() 
    {
        assertTrue(DeleteSeries("103"));
        assertNull(SearchSeries("103"));
    }

    @Test
    public void TestDeleteSeries_SeriesNotFound() 
    {
        assertFalse(DeleteSeries("000"));
    }

    @Test
    public void TestSeriesAgeRestriction_AgeValid() 
    {
        assertTrue(isValidAge("2"));
        assertTrue(isValidAge("18"));
        assertTrue(isValidAge("10"));
    }

    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInvalid() 
    {
        assertFalse(isValidAge("0"));
        assertFalse(isValidAge("19"));
        assertFalse(isValidAge("abc"));
        assertFalse(isValidAge(""));
    }

    private boolean isValidAge(String ageStr) 
    {
        try 
        {
            int age = Integer.parseInt(ageStr);
            return age >= 2 && age <= 18;
        } 
        
        catch (NumberFormatException e) 
        {
            return false;
        }
    }
}
